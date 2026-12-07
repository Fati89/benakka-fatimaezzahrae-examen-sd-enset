package benakka.transferservice.query.model;

import benakka.transferservice.command.enums.PersonType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Beneficiary {
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

}