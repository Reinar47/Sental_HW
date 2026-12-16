package ru.sental.bankkafkaconsumer.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;
import ru.sental.bankkafkaconsumer.model.dto.TransferDto;
import ru.sental.bankkafkaconsumer.service.TransferConsumerService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class bankKafkaListener {

    private final TransferConsumerService transferConsumerService;

    @KafkaListener(topics = "${spring.kafka.producer.bank-transfer-topic}",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "batchFactory")
    public void processBatch(List<TransferDto> dtos, Acknowledgment ack) {

        for (TransferDto transferDto : dtos) {
            log.info("Начало обработки перевода: id: {}, from: {}, to: {}, amount: {}",
                    transferDto.getTransferId(), transferDto.getFromAccountId(),
                    transferDto.getToAccountId(), transferDto.getAmount());

            try {
                transferConsumerService.executeTransfer(transferDto);

            } catch (RuntimeException e) {

                log.error("Трансакция не удалась id: {}: {}", transferDto.getTransferId(), e.getMessage());
                transferConsumerService.saveFailedTransfer(transferDto);
            }
        }
        ack.acknowledge();
    }

}
