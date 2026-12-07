package benakka.transferservice.query.entities;

import benakka.transferservice.command.enums.TransferStatus;
import benakka.transferservice.command.enums.TransferType;
import benakka.transferservice.query.model.Beneficiary;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.*;
import java.util.Date;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder
public class Transfer {
    @Id
    private String id;
    private String beneficiaryId;
    private String debitAccountRib;
    private double amount;
    private String description;
    private Date date;
    private TransferType type;
    private TransferStatus status;

    @Transient
    private Beneficiary beneficiary;

}
