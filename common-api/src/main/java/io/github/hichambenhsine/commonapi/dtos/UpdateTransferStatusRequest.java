package io.github.hichambenhsine.commonapi.dtos;

import jakarta.validation.constraints.NotNull;
import io.github.hichambenhsine.commonapi.enums.TransferStatus;

public class UpdateTransferStatusRequest {
    @NotNull
    private TransferStatus status;
    private String reason;

    public TransferStatus getStatus() { return status; }
    public void setStatus(TransferStatus status) { this.status = status; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
