package ru.sental.bankkafkaproducer.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.sental.bankkafkaproducer.model.dto.TransferDto;
import ru.sental.bankkafkaproducer.service.TransferService;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class TransferServiceImpl implements TransferService {

    @Override
    public TransferDto newTransfer() {

        long fromAccountId = generateRandomLong();
        long toAccountId = generateRandomLong();

        while (fromAccountId == toAccountId) {
            toAccountId = generateRandomLong();
        }

        TransferDto transferDto = TransferDto.builder()
                .transferId(UUID.randomUUID())
                .fromAccountId(fromAccountId)
                .toAccountId(toAccountId)
                .amount(BigDecimal.valueOf(generateRandomLong()))
                .build();

        return transferDto;
    }


    private long generateRandomLong() {
        return ThreadLocalRandom.current().nextInt(1, 1001);
    }

}
