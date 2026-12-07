package io.github.hichambenhsine.commonapi.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import io.github.hichambenhsine.commonapi.enums.TransferType;
import java.math.BigDecimal;
import java.time.Instant;

public class CreateTransferCommand {
    @TargetAggregateIdentifier
    private final String transferId;
    private final String beneficiaryId;
    private final String sourceRib;
    private final BigDecimal amount;
    private final String description;
    private final Instant date;
    private final TransferType type;

    public CreateTransferCommand(String transferId, String beneficiaryId, String sourceRib,
                                 BigDecimal amount, String description, Instant date, TransferType type) {
        this.transferId = transferId;
        this.beneficiaryId = beneficiaryId;
        this.sourceRib = sourceRib;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.type = type;
    }

    public String getTransferId() { return transferId; }
    public String getBeneficiaryId() { return beneficiaryId; }
    public String getSourceRib() { return sourceRib; }
    public BigDecimal getAmount() { return amount; }
    public String getDescription() { return description; }
    public Instant getDate() { return date; }
    public TransferType getType() { return type; }
}
