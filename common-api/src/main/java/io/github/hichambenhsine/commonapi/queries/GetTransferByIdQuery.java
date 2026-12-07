package io.github.hichambenhsine.commonapi.queries;

public class GetTransferByIdQuery {
    private final String transferId;
    public GetTransferByIdQuery(String transferId) { this.transferId = transferId; }
    public String getTransferId() { return transferId; }
}
