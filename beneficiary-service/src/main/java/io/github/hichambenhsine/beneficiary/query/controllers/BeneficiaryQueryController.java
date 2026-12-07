package io.github.hichambenhsine.beneficiary.query.controllers;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import io.github.hichambenhsine.beneficiary.query.entities.BeneficiaryEntity;
import io.github.hichambenhsine.commonapi.queries.GetAllBeneficiariesQuery;
import io.github.hichambenhsine.commonapi.queries.GetBeneficiaryByIdQuery;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/beneficiaries")
public class BeneficiaryQueryController {

    private final QueryGateway queryGateway;

    public BeneficiaryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<BeneficiaryEntity>> all() {
        return queryGateway.query(new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(BeneficiaryEntity.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<BeneficiaryEntity> byId(@PathVariable String id) {
        return queryGateway.query(new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(BeneficiaryEntity.class));
    }
}
