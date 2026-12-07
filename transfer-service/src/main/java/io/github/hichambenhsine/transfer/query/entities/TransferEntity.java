package io.github.hichambenhsine.transfer.query.entities;

import jakarta.persistence.*;
import io.github.hichambenhsine.commonapi.enums.TransferStatus;
import io.github.hichambenhsine.commonapi.enums.TransferType;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "transfers")
public class TransferEntity {
    @Id
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private Instant date;
    @Enumerated(EnumType.STRING)
    private TransferType type;
    @Enumerated(EnumType.STRING)
    private TransferStatus status;

    public TransferEntity() {}

    public TransferEntity(String id, String beneficiaryId, String sourceRib, BigDecimal amount,
                          String description, Instant date, TransferType type, TransferStatus status) {
        this.id = id;
        this.beneficiaryId = beneficiaryId;
        this.sourceRib = sourceRib;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.type = type;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getBeneficiaryId() { return beneficiaryId; }
    public void setBeneficiaryId(String beneficiaryId) { this.beneficiaryId = beneficiaryId; }
    public String getSourceRib() { return sourceRib; }
    public void setSourceRib(String sourceRib) { this.sourceRib = sourceRib; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Instant getDate() { return date; }
    public void setDate(Instant date) { this.date = date; }
    public TransferType getType() { return type; }
    public void setType(TransferType type) { this.type = type; }
    public TransferStatus getStatus() { return status; }
    public void setStatus(TransferStatus status) { this.status = status; }
}
