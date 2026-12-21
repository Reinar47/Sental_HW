package ru.sental.bankkafkaconsumer.model.dto;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;


@Getter
public class TransferDto {

    private UUID transferId;

    private long fromAccountId;

    private long toAccountId;

    private BigDecimal amount;

}
