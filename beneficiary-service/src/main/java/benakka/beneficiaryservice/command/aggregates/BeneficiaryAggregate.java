package benakka.beneficiaryservice.command.aggregates;

import benakka.beneficiaryservice.command.commands.AddBeneficiaryCommand;
import benakka.beneficiaryservice.command.enums.PersonType;
import benakka.beneficiaryservice.events.*;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class BeneficiaryAggregate {
    @AggregateIdentifier
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

    public BeneficiaryAggregate(){}

    private boolean validateRib(String rib) {
        return rib != null && rib.matches("\\d{24}");
    }

    @CommandHandler
    public BeneficiaryAggregate(AddBeneficiaryCommand command){

        if (!validateRib(command.getRib())) {
            throw new IllegalArgumentException("Invalid RIB");
        }
        log.info("############## AddBeneficiaryCommand Received ##############");
        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.getId(),
                command.getFirstName(),
                command.getLastName(),
                command.getRib(),
                command.getPersonType()
        ));
    }
    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event){
        log.info("############## BeneficiaryCreatedEvent Occured ##############");
        this.id = event.getId();
        this.firstName = event.getFirstName();
        this.lastName = event.getLastName();
        this.rib = event.getRib();
        this.personType = event.getPersonType();
    }



}
