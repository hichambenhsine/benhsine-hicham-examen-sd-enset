package io.github.hichambenhsine.beneficiary.command.aggregates;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import io.github.hichambenhsine.commonapi.commands.CreateBeneficiaryCommand;
import io.github.hichambenhsine.commonapi.commands.UpdateBeneficiaryCommand;
import io.github.hichambenhsine.commonapi.enums.BeneficiaryType;
import io.github.hichambenhsine.commonapi.events.BeneficiaryCreatedEvent;
import io.github.hichambenhsine.commonapi.events.BeneficiaryUpdatedEvent;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String beneficiaryId;
    private String nom;
    private String prenom;
    private String rib;
    private BeneficiaryType type;

    public BeneficiaryAggregate() {
        // Requis par Axon
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {
        validateRib(command.getRib());
        if (command.getNom() == null || command.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom du beneficiaire est obligatoire");
        }
        if (command.getPrenom() == null || command.getPrenom().isBlank()) {
            throw new IllegalArgumentException("Le prenom du beneficiaire est obligatoire");
        }
        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.getBeneficiaryId(),
                command.getNom(),
                command.getPrenom(),
                command.getRib(),
                command.getType()
        ));
    }

    @CommandHandler
    public void handle(UpdateBeneficiaryCommand command) {
        validateRib(command.getRib());
        AggregateLifecycle.apply(new BeneficiaryUpdatedEvent(
                command.getBeneficiaryId(),
                command.getNom(),
                command.getPrenom(),
                command.getRib()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.beneficiaryId = event.getBeneficiaryId();
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.rib = event.getRib();
        this.type = event.getType();
    }

    @EventSourcingHandler
    public void on(BeneficiaryUpdatedEvent event) {
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.rib = event.getRib();
    }

    /**
     * Simulation de la validation du RIB pour le POC.
     * Regle appliquee : un RIB valide contient exactement 24 chiffres.
     */
    private void validateRib(String rib) {
        boolean valid = isRibValid(rib);
        if (!valid) {
            throw new IllegalArgumentException("RIB invalide : le RIB doit contenir exactement 24 chiffres");
        }
    }

    private boolean isRibValid(String rib) {
        return rib != null && rib.matches("\\d{24}");
    }
}
