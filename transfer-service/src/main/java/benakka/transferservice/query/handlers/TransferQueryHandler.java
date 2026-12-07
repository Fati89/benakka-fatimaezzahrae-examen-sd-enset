package benakka.transferservice.query.handlers;

import benakka.transferservice.query.entities.Transfer;
import benakka.transferservice.query.queries.GetAllTransfersQuery;
import benakka.transferservice.query.queries.GetTransferQuery;
import benakka.transferservice.query.repository.TransferRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransferQueryHandler {
    private TransferRepository transferRepository;

    public TransferQueryHandler(TransferRepository transferRepository) {
        this.transferRepository = transferRepository;
    }

    @QueryHandler
    public List<Transfer> on(GetAllTransfersQuery query){
        return transferRepository.findAll();
    }

    @QueryHandler
    public Transfer on(GetTransferQuery query){
        return transferRepository.findById(query.getId()).get();
    }


}
