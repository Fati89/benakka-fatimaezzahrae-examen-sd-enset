package benakka.transferservice.command.aggregates;

import benakka.transferservice.command.commands.AddTransferCommand;
import benakka.transferservice.command.enums.PersonType;
import benakka.transferservice.command.enums.TransferStatus;
import benakka.transferservice.command.enums.TransferType;
import benakka.transferservice.events.TransferCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.Date;

@Aggregate
@Slf4j
public class TransferAggregate {
    @AggregateIdentifier
    private String id;
    private String beneficiaryId;
    private String debitAccountRib;
    private double amount;
    private String description;
    private Date date;
    private TransferType type;
    private TransferStatus status;

    public TransferAggregate(){}

    private boolean valideAmount(double amount){
        return amount >= 100;
    }

    @CommandHandler
    public TransferAggregate(AddTransferCommand command){
        if(!valideAmount(command.getAmount())) {
            throw new IllegalArgumentException(
                    "Transfer amount must be greater than 100 DH"
            );
        }
        log.info("############## AddTransferCommand Received ##############");
        AggregateLifecycle.apply(new TransferCreatedEvent(
                command.getId(),
                command.getBeneficiaryId(),
                command.getDebitAccountRib(),
                command.getAmount(),
                command.getDescription(),
                command.getDate(),
                command.getType(),
                command.getStatus()
        ));
    }
    @EventSourcingHandler
    public void on(TransferCreatedEvent event){
        log.info("############## TransferCreatedEvent Occured ##############");
        this.id = event.getId();
        this.beneficiaryId = event.getBeneficiaryId();
        this.debitAccountRib = event.getDebitAccountRib();
        this.amount = event.getAmount();
        this.description = event.getDescription();
        this.date = event.getDate();
        this.type = event.getType();
        this.status = event.getStatus();
    }



}
