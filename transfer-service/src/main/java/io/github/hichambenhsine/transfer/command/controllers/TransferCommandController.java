package io.github.hichambenhsine.transfer.command.controllers;

import jakarta.validation.Valid;
import org.axonframework.commandhandling.gateway.CommandGateway;
import io.github.hichambenhsine.commonapi.commands.CreateTransferCommand;
import io.github.hichambenhsine.commonapi.commands.UpdateTransferStatusCommand;
import io.github.hichambenhsine.commonapi.dtos.CreateTransferRequest;
import io.github.hichambenhsine.commonapi.dtos.UpdateTransferStatusRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/transfers")
public class TransferCommandController {

    private final CommandGateway commandGateway;

    public TransferCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<ResponseEntity<Map<String, String>>> create(@Valid @RequestBody CreateTransferRequest request) {
        String id = UUID.randomUUID().toString();
        return commandGateway.send(new CreateTransferCommand(
                id,
                request.getBeneficiaryId(),
                request.getSourceRib(),
                request.getAmount(),
                request.getDescription(),
                Instant.now(),
                request.getType()
        )).thenApply(r -> ResponseEntity.status(HttpStatus.CREATED).body(Map.of("transferId", id)));
    }

    @PutMapping("/{id}/status")
    public CompletableFuture<ResponseEntity<String>> updateStatus(@PathVariable String id,
                                                                  @Valid @RequestBody UpdateTransferStatusRequest request) {
        return commandGateway.send(new UpdateTransferStatusCommand(id, request.getStatus(), request.getReason()))
                .thenApply(r -> ResponseEntity.ok("Statut du virement mis a jour"));
    }

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    public ResponseEntity<Map<String, String>> handleBusiness(RuntimeException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }
}
