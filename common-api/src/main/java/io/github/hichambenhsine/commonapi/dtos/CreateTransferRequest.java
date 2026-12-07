package io.github.hichambenhsine.commonapi.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import io.github.hichambenhsine.commonapi.enums.TransferType;
import java.math.BigDecimal;

public class CreateTransferRequest {
    @NotBlank
    private String beneficiaryId;
    @NotBlank
    private String sourceRib;
    @NotNull
    @DecimalMin(value = "100.01", message = "Le montant doit etre strictement superieur a 100 DH")
    private BigDecimal amount;
    private String description;
    @NotNull
    private TransferType type;

    public String getBeneficiaryId() { return beneficiaryId; }
    public void setBeneficiaryId(String beneficiaryId) { this.beneficiaryId = beneficiaryId; }
    public String getSourceRib() { return sourceRib; }
    public void setSourceRib(String sourceRib) { this.sourceRib = sourceRib; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public TransferType getType() { return type; }
    public void setType(TransferType type) { this.type = type; }
}
