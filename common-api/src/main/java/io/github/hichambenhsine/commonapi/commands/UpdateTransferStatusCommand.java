package io.github.hichambenhsine.commonapi.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import io.github.hichambenhsine.commonapi.enums.TransferStatus;

public class UpdateTransferStatusCommand {
    @TargetAggregateIdentifier
    private final String transferId;
    private final TransferStatus status;
    private final String reason;

    public UpdateTransferStatusCommand(String transferId, TransferStatus status, String reason) {
        this.transferId = transferId;
        this.status = status;
        this.reason = reason;
    }

    public String getTransferId() { return transferId; }
    public TransferStatus getStatus() { return status; }
    public String getReason() { return reason; }
}
