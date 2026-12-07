package benakka.beneficiaryservice.query.handlers;

import benakka.beneficiaryservice.events.*;
import benakka.beneficiaryservice.query.entities.Beneficiary;
import benakka.beneficiaryservice.query.repository.BeneficiaryRepository;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BeneficiaryEventHandler {
    private BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryEventHandler(BeneficiaryRepository beneficiaryRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent event){
        log.info("================ Query Side BeneficiaryCreatedEvent Received ================");
        Beneficiary beneficiary = Beneficiary.builder()
                .id(event.getId())
                .firstName(event.getFirstName())
                .lastName(event.getLastName())
                .rib(event.getRib())
                .personType(event.getPersonType())
                .build();
        beneficiaryRepository.save(beneficiary);
    }
}
