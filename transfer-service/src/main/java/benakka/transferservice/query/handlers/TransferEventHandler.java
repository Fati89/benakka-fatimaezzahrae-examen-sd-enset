package benakka.transferservice.query.handlers;

import benakka.transferservice.events.TransferCreatedEvent;
import benakka.transferservice.query.entities.Transfer;
import benakka.transferservice.query.repository.TransferRepository;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class TransferEventHandler {
    private TransferRepository transferRepository;

    public TransferEventHandler(TransferRepository transferRepository) {
        this.transferRepository = transferRepository;
    }

    @EventHandler
    public void on(TransferCreatedEvent event){
        log.info("================ Query Side TransferCreatedEvent Received ================");
        Transfer transfer = Transfer.builder()
                .id(event.getId())
                .beneficiaryId(event.getBeneficiaryId())
                .debitAccountRib(event.getDebitAccountRib())
                .amount(event.getAmount())
                .description(event.getDescription())
                .date(event.getDate())
                .type(event.getType())
                .status(event.getStatus())
                .build();
        transferRepository.save(transfer);
    }
}
