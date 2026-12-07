package benakka.beneficiaryservice.query.handlers;

import benakka.beneficiaryservice.query.entities.Beneficiary;
import benakka.beneficiaryservice.query.queries.GetBeneficiaryQuery;
import benakka.beneficiaryservice.query.queries.GetAllBeneficiarysQuery;
import benakka.beneficiaryservice.query.repository.BeneficiaryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BeneficiaryQueryHandler {
    private BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryQueryHandler(BeneficiaryRepository beneficiaryRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
    }

    @QueryHandler
    public List<Beneficiary> on(GetAllBeneficiarysQuery query){
        return beneficiaryRepository.findAll();
    }

    @QueryHandler
    public Beneficiary on(GetBeneficiaryQuery query){
        return beneficiaryRepository.findById(query.getId()).get();
    }


}
