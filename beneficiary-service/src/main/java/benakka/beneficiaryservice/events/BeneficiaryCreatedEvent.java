package benakka.beneficiaryservice.events;

import benakka.beneficiaryservice.command.enums.PersonType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class BeneficiaryCreatedEvent {
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;
}
