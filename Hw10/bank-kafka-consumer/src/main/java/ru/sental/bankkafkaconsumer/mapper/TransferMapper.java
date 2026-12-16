package ru.sental.bankkafkaconsumer.mapper;

import org.mapstruct.Mapper;
import ru.sental.bankkafkaconsumer.model.dto.TransferDto;
import ru.sental.bankkafkaconsumer.model.entity.Transfer;

@Mapper(componentModel = "spring")
public interface TransferMapper {

    Transfer toNewTransfer(TransferDto transferDto);

}
