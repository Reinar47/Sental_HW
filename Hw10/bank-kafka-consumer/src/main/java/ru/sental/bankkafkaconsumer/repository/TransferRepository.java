package ru.sental.bankkafkaconsumer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.sental.bankkafkaconsumer.model.entity.Transfer;

import java.util.UUID;

public interface TransferRepository extends JpaRepository<Transfer, UUID> {
}
