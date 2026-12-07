package benakka.transferservice.query.handlers;

import benakka.transferservice.openfeign.BeneficiaryRestClient;
import benakka.transferservice.query.entities.Transfer;
import benakka.transferservice.query.model.Beneficiary;
import benakka.transferservice.query.queries.GetAllTransfersQuery;
import benakka.transferservice.query.queries.GetTransferQuery;
import benakka.transferservice.query.repository.TransferRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransferQueryHandler {
    private TransferRepository transferRepository;
    private BeneficiaryRestClient beneficiaryRestClient;

    public TransferQueryHandler(TransferRepository transferRepository, BeneficiaryRestClient beneficiaryRestClient) {
        this.transferRepository = transferRepository;
        this.beneficiaryRestClient = beneficiaryRestClient;
    }

    @QueryHandler
    public List<Transfer> on(GetAllTransfersQuery query){
        List<Transfer> transfers = transferRepository.findAll();

        transfers.forEach(transfer -> {

            Beneficiary beneficiary = beneficiaryRestClient.getBeneficiaryById(transfer.getBeneficiaryId());
            transfer.setBeneficiary(beneficiary);
        });

        return transfers;
    }

    @QueryHandler
    public Transfer on(GetTransferQuery query){
        return transferRepository.findById(query.getId()).get();
    }


}
