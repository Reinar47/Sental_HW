package ru.sental.bankkafkaproducer.model.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Builder
public class TransferDto {

    private UUID transferId;

    private long fromAccountId;

    private long toAccountId;

    private BigDecimal amount;

}
