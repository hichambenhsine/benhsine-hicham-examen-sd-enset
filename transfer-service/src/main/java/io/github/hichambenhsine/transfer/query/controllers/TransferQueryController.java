package io.github.hichambenhsine.transfer.query.controllers;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import io.github.hichambenhsine.commonapi.queries.GetAllTransfersQuery;
import io.github.hichambenhsine.commonapi.queries.GetTransferByIdQuery;
import io.github.hichambenhsine.transfer.query.entities.TransferEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/transfers")
public class TransferQueryController {

    private final QueryGateway queryGateway;

    public TransferQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<TransferEntity>> all() {
        return queryGateway.query(new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(TransferEntity.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<TransferEntity> byId(@PathVariable String id) {
        return queryGateway.query(new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(TransferEntity.class));
    }
}
