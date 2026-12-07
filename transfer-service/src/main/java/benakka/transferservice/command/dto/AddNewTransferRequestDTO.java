package benakka.transferservice.command.dto;

import benakka.transferservice.command.enums.TransferStatus;
import benakka.transferservice.command.enums.TransferType;

import java.util.Date;

public record AddNewTransferRequestDTO(String beneficiaryId,String debitAccountRib, double amount, String description, Date date, TransferType type, TransferStatus status){
}