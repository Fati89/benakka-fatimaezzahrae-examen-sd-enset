package benakka.transferservice.query.model;

import benakka.transferservice.command.enums.PersonType;
import jakarta.persistence.Id;

public class Beneficiary {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

}