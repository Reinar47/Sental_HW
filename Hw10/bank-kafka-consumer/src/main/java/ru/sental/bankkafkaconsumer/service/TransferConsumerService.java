package ru.sental.bankkafkaconsumer.service;

import jakarta.transaction.Transactional;
import ru.sental.bankkafkaconsumer.model.dto.TransferDto;

public interface TransferConsumerService {

    void executeTransfer(TransferDto transferDto);

    void saveFailedTransfer(TransferDto transferDto);
}
