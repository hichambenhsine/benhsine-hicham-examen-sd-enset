package io.github.hichambenhsine.beneficiary.query.services;

import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import io.github.hichambenhsine.beneficiary.query.entities.BeneficiaryEntity;
import io.github.hichambenhsine.beneficiary.query.repositories.BeneficiaryRepository;
import io.github.hichambenhsine.commonapi.events.BeneficiaryCreatedEvent;
import io.github.hichambenhsine.commonapi.events.BeneficiaryUpdatedEvent;
import io.github.hichambenhsine.commonapi.queries.GetAllBeneficiariesQuery;
import io.github.hichambenhsine.commonapi.queries.GetBeneficiaryByIdQuery;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BeneficiaryEventHandlerService {

    private final BeneficiaryRepository repository;

    public BeneficiaryEventHandlerService(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {
        repository.save(new BeneficiaryEntity(
                event.getBeneficiaryId(),
                event.getNom(),
                event.getPrenom(),
                event.getRib(),
                event.getType()
        ));
    }

    @EventHandler
    public void on(BeneficiaryUpdatedEvent event) {
        BeneficiaryEntity entity = repository.findById(event.getBeneficiaryId())
                .orElseThrow(() -> new IllegalStateException("Beneficiaire introuvable pour la mise a jour"));
        entity.setNom(event.getNom());
        entity.setPrenom(event.getPrenom());
        entity.setRib(event.getRib());
        repository.save(entity);
    }

    @QueryHandler
    public List<BeneficiaryEntity> on(GetAllBeneficiariesQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public BeneficiaryEntity on(GetBeneficiaryByIdQuery query) {
        return repository.findById(query.getBeneficiaryId()).orElse(null);
    }
}
