package ru.sental.bankkafkaconsumer.service;

import ru.sental.bankkafkaconsumer.model.dto.TransferDto;

public interface TransferConsumerService {

    void executeTransfer(TransferDto transferDto);

    void saveFailedTransfer(TransferDto transferDto);
}
