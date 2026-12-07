package benakka.beneficiaryservice.query.controllers;

import benakka.beneficiaryservice.query.entities.Beneficiary;
import benakka.beneficiaryservice.query.queries.GetBeneficiaryQuery;
import benakka.beneficiaryservice.query.queries.GetAllBeneficiarysQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/beneficiarys")
public class BeneficiaryQueryController {
    private QueryGateway queryGateway;

    public BeneficiaryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Beneficiary>> getAllBeneficiary(){
        CompletableFuture<List<Beneficiary>> response = queryGateway.query(
                new GetAllBeneficiarysQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiary.class));
        return response;
    }

    @GetMapping("/beneficiary/{beneficiaryId}")
    public CompletableFuture<Beneficiary> getBeneficiaryStatement(@PathVariable String beneficiaryId) {
        return queryGateway.query(
                new GetBeneficiaryQuery(beneficiaryId),
                ResponseTypes.instanceOf(Beneficiary.class));
    }
}

