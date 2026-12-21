package ru.sental.bankkafkaproducer.utils;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.sental.bankkafkaproducer.model.entity.Account;
import ru.sental.bankkafkaproducer.repository.AccountRepository;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@Getter
@Component
@RequiredArgsConstructor
public class AccountInitializer {

    private final AccountRepository accountRepository;
    Map<Long, Account> accounts = new HashMap<>();

    @PostConstruct
    public void fillDataBase() throws Exception {
        if (accountRepository.count() != 0) {
            for (int i = 1; i <= 1000; i++) {
                Optional<Account> account = accountRepository.findById((long) i);

                if (account.isEmpty()) {
                    throw new Exception(String.format("Account not found with id: %s", i));
                }

                log.info("Account with id: {} loaded into memory", account.get().getId());
                accounts.put(account.get().getId(), account.get());
            }
        } else {
            log.info("Generating 1000 accounts...");
            for (int i = 1; i <= 1000; i++) {
                BigDecimal balance = BigDecimal.valueOf(ThreadLocalRandom.current().nextInt(10, 1001));

                Account newAccount = Account.builder()
                        .Id((long) i)
                        .balance(balance)
                        .build();

                accountRepository.save(newAccount);
                accounts.put(newAccount.getId(), newAccount);
            }
            log.info("1000 accounts generated and loaded {} into memory", accounts.size());
        }
    }
}
