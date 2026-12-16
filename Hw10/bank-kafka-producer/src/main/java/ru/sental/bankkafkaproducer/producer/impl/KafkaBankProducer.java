package ru.sental.bankkafkaproducer.producer.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.sental.bankkafkaproducer.exception.KafkaSendException;
import ru.sental.bankkafkaproducer.model.dto.TransferDto;
import ru.sental.bankkafkaproducer.producer.KafkaDtoProducer;


@Slf4j
@RequiredArgsConstructor
@Service
public class KafkaBankProducer implements KafkaDtoProducer {

    private final KafkaTemplate<String, TransferDto> kafkaTemplate;

    @Value("${spring.kafka.producer.bank-producer-topic}")
    private String bankProducerTopic;

    @Override
    public void bankTransfer(TransferDto transferDto) {
        String key = String.valueOf(transferDto.getTransferId());
        try {
            kafkaTemplate.executeInTransaction(operations -> {
                operations.send(bankProducerTopic, key, transferDto);
                return null;
            });

            log.info("Отправка перевода: id: {}, from: {}, to: {}, amount: {}", transferDto.getTransferId(),
                    transferDto.getFromAccountId(), transferDto.getToAccountId(), transferDto.getAmount());
        } catch (Exception e) {
            throw new KafkaSendException("Error to send message throw kafka with id: " + transferDto.getTransferId());
        }
    }
}
