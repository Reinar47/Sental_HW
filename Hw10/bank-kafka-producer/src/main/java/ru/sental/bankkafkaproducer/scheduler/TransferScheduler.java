package ru.sental.bankkafkaproducer.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.sental.bankkafkaproducer.producer.KafkaDtoProducer;
import ru.sental.bankkafkaproducer.service.TransferService;

@Component
@RequiredArgsConstructor
public class TransferScheduler {

    private final KafkaDtoProducer kafkaDtoProducer;
    private final TransferService transferService;

    @Scheduled(fixedDelayString = "${scheduler.fixed-delay-ms}")
    public void processNewTransfer() {

        kafkaDtoProducer.bankTransfer(transferService.newTransfer());

    }
}