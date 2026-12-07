package io.github.hichambenhsine.transfer.command.aggregates;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import io.github.hichambenhsine.commonapi.commands.CreateTransferCommand;
import io.github.hichambenhsine.commonapi.commands.UpdateTransferStatusCommand;
import io.github.hichambenhsine.commonapi.enums.TransferStatus;
import io.github.hichambenhsine.commonapi.events.TransferCreatedEvent;
import io.github.hichambenhsine.commonapi.events.TransferStatusUpdatedEvent;

import java.math.BigDecimal;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

@Aggregate
public class TransferAggregate {

    @AggregateIdentifier
    private String transferId;
    private TransferStatus status;

    private static final Map<TransferStatus, Set<TransferStatus>> ALLOWED = Map.of(
            TransferStatus.PENDING, EnumSet.of(TransferStatus.EXECUTED, TransferStatus.REJECTED, TransferStatus.CANCELED),
            TransferStatus.EXECUTED, EnumSet.noneOf(TransferStatus.class),
            TransferStatus.REJECTED, EnumSet.noneOf(TransferStatus.class),
            TransferStatus.CANCELED, EnumSet.noneOf(TransferStatus.class)
    );

    public TransferAggregate() {
        // Requis par Axon
    }

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {
        if (command.getAmount() == null || command.getAmount().compareTo(new BigDecimal("100")) <= 0) {
            throw new IllegalArgumentException("Le montant du virement doit etre strictement superieur a 100 DH");
        }
        if (!hasSufficientBalance(command.getSourceRib(), command.getAmount())) {
            throw new IllegalArgumentException("Solde insuffisant pour effectuer ce virement");
        }
        AggregateLifecycle.apply(new TransferCreatedEvent(
                command.getTransferId(),
                command.getBeneficiaryId(),
                command.getSourceRib(),
                command.getAmount(),
                command.getDescription(),
                command.getDate(),
                command.getType(),
                TransferStatus.PENDING
        ));
    }

    @CommandHandler
    public void handle(UpdateTransferStatusCommand command) {
        Set<TransferStatus> allowed = ALLOWED.getOrDefault(this.status, EnumSet.noneOf(TransferStatus.class));
        if (!allowed.contains(command.getStatus())) {
            throw new IllegalStateException("Transition d'etat non autorisee: " + this.status + " -> " + command.getStatus());
        }
        AggregateLifecycle.apply(new TransferStatusUpdatedEvent(
                command.getTransferId(),
                command.getStatus(),
                command.getReason()
        ));
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.transferId = event.getTransferId();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {
        this.status = event.getStatus();
    }

    /**
     * Simulation de la verification du solde pour le POC.
     * Regle appliquee : tout compte source dont le RIB se termine par un chiffre pair
     * dispose d'un solde suffisant, sinon le solde est considere insuffisant.
     */
    private boolean hasSufficientBalance(String sourceRib, BigDecimal amount) {
        if (sourceRib == null || sourceRib.length() < 1 || !sourceRib.matches("\\d{24}")) {
            return false;
        }
        int lastDigit = Character.getNumericValue(sourceRib.charAt(sourceRib.length() - 1));
        return lastDigit % 2 == 0 && amount.compareTo(new BigDecimal("50000")) <= 0;
    }
}
