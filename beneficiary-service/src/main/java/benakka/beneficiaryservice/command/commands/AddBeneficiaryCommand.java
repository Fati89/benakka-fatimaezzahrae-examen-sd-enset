package benakka.beneficiaryservice.command.commands;

import benakka.beneficiaryservice.command.enums.PersonType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class AddBeneficiaryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;
}
