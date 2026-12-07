package io.github.hichambenhsine.transfer.query.services;

import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import io.github.hichambenhsine.commonapi.events.TransferCreatedEvent;
import io.github.hichambenhsine.commonapi.events.TransferStatusUpdatedEvent;
import io.github.hichambenhsine.commonapi.queries.GetAllTransfersQuery;
import io.github.hichambenhsine.commonapi.queries.GetTransferByIdQuery;
import io.github.hichambenhsine.transfer.query.entities.TransferEntity;
import io.github.hichambenhsine.transfer.query.repositories.TransferRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransferEventHandlerService {

    private final TransferRepository repository;

    public TransferEventHandlerService(TransferRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(TransferCreatedEvent event) {
        repository.save(new TransferEntity(
                event.getTransferId(),
                event.getBeneficiaryId(),
                event.getSourceRib(),
                event.getAmount(),
                event.getDescription(),
                event.getDate(),
                event.getType(),
                event.getStatus()
        ));
    }

    @EventHandler
    public void on(TransferStatusUpdatedEvent event) {
        TransferEntity entity = repository.findById(event.getTransferId())
                .orElseThrow(() -> new IllegalStateException("Virement introuvable pour la mise a jour"));
        entity.setStatus(event.getStatus());
        repository.save(entity);
    }

    @QueryHandler
    public List<TransferEntity> on(GetAllTransfersQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public TransferEntity on(GetTransferByIdQuery query) {
        return repository.findById(query.getTransferId()).orElse(null);
    }
}
