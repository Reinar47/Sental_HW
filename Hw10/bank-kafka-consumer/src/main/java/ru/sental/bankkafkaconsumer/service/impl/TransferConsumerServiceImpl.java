package ru.sental.bankkafkaconsumer.service.impl;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.sental.bankkafkaconsumer.exception.EntityNotFoundException;
import ru.sental.bankkafkaconsumer.exception.InsufficientFundsException;
import ru.sental.bankkafkaconsumer.mapper.TransferMapper;
import ru.sental.bankkafkaconsumer.model.constant.Status;
import ru.sental.bankkafkaconsumer.model.dto.TransferDto;
import ru.sental.bankkafkaconsumer.model.entity.Account;
import ru.sental.bankkafkaconsumer.model.entity.Transfer;
import ru.sental.bankkafkaconsumer.repository.AccountRepository;
import ru.sental.bankkafkaconsumer.repository.TransferRepository;
import ru.sental.bankkafkaconsumer.service.TransferConsumerService;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransferConsumerServiceImpl implements TransferConsumerService {


    private final TransferRepository transferRepository;
    private final AccountRepository accountRepository;
    private final TransferMapper transferMapper;

    @Override
    @Transactional
    public void executeTransfer(TransferDto transferDto) {

        Account from = accountRepository.findById(transferDto.getFromAccountId())
                .orElseThrow(() -> new EntityNotFoundException("From account not found: " + transferDto.getFromAccountId()));
        Account to = accountRepository.findById(transferDto.getToAccountId())
                .orElseThrow(() -> new EntityNotFoundException("To account not found: " + transferDto.getToAccountId()));

        if (from.getBalance().compareTo(transferDto.getAmount()) < 0){
            log.info("На счету с id: {} недостаточно денег", from.getId());
            throw new InsufficientFundsException("Insufficient funds on account " + from.getBalance());
        }

        from.setBalance(from.getBalance().subtract(transferDto.getAmount()));
        to.setBalance(to.getBalance().add(transferDto.getAmount()));

        Transfer newTransfer = transferMapper.toNewTransfer(transferDto);
        newTransfer.setStatus(Status.DONE);

        transferRepository.save(newTransfer);
        accountRepository.save(from);
        accountRepository.save(to);
        log.info("Перевод с id: {} завершился успешно", transferDto.getTransferId());
    }

    @Override
    @Transactional
    public void saveFailedTransfer(TransferDto transferDto){

        Transfer newTransfer = transferMapper.toNewTransfer(transferDto);
        newTransfer.setStatus(Status.ERROR);

        log.info("Не удалось сделать перевод с id: {} ", transferDto.getTransferId());

        transferRepository.save(newTransfer);
    }
}
