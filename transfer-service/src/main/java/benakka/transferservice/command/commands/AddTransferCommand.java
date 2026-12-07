package benakka.transferservice.command.commands;

import benakka.transferservice.command.enums.TransferStatus;
import benakka.transferservice.command.enums.TransferType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.Date;

@Getter @AllArgsConstructor
public class AddTransferCommand {
    @TargetAggregateIdentifier
    private String id;
    private String beneficiaryId;
    private String debitAccountRib;
    private double amount;
    private String description;
    private Date date;
    private TransferType type;
    private TransferStatus status;
}
