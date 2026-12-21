package ru.sental.bankkafkaproducer.producer;

import ru.sental.bankkafkaproducer.model.dto.TransferDto;

public interface KafkaDtoProducer {

    void bankTransfer(TransferDto dto);
}
