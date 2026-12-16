package ru.sental.bankkafkaproducer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.sental.bankkafkaproducer.model.entity.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

}
