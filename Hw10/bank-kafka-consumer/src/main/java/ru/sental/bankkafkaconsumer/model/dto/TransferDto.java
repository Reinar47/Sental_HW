package ru.sental.bankkafkaconsumer.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class TransferDto {

    private UUID transferId;

    private long fromAccountId;

    private long toAccountId;

    private BigDecimal amount;

}
