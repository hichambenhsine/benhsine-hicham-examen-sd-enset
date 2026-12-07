package io.github.hichambenhsine.beneficiary.command.controllers;

import jakarta.validation.Valid;
import org.axonframework.commandhandling.gateway.CommandGateway;
import io.github.hichambenhsine.commonapi.commands.CreateBeneficiaryCommand;
import io.github.hichambenhsine.commonapi.commands.UpdateBeneficiaryCommand;
import io.github.hichambenhsine.commonapi.dtos.CreateBeneficiaryRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/beneficiaries")
public class BeneficiaryCommandController {

    private final CommandGateway commandGateway;

    public BeneficiaryCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<ResponseEntity<Map<String, String>>> create(@Valid @RequestBody CreateBeneficiaryRequest request) {
        String id = UUID.randomUUID().toString();
        return commandGateway.send(new CreateBeneficiaryCommand(
                id, request.getNom(), request.getPrenom(), request.getRib(), request.getType()
        )).thenApply(result -> ResponseEntity.status(HttpStatus.CREATED).body(Map.of("beneficiaryId", id)));
    }

    @PutMapping("/{id}")
    public CompletableFuture<ResponseEntity<String>> update(@PathVariable String id,
                                                            @Valid @RequestBody CreateBeneficiaryRequest request) {
        return commandGateway.send(new UpdateBeneficiaryCommand(
                id, request.getNom(), request.getPrenom(), request.getRib()
        )).thenApply(result -> ResponseEntity.ok("Beneficiaire mis a jour"));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }
}
