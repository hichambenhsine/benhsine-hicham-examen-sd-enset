package io.github.hichambenhsine.transfer.query.repositories;

import io.github.hichambenhsine.transfer.query.entities.TransferEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<TransferEntity, String> {
}
