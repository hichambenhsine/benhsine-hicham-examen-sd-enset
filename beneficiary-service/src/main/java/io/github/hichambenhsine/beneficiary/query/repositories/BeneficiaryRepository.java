package io.github.hichambenhsine.beneficiary.query.repositories;

import io.github.hichambenhsine.beneficiary.query.entities.BeneficiaryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository extends JpaRepository<BeneficiaryEntity, String> {
}
