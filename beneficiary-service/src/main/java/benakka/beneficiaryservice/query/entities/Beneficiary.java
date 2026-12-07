package benakka.beneficiaryservice.query.entities;

import benakka.beneficiaryservice.command.enums.PersonType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder
public class Beneficiary {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

}
