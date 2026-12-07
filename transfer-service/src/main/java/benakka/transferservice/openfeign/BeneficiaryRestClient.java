package benakka.transferservice.openfeign;

import benakka.transferservice.command.enums.PersonType;
import benakka.transferservice.query.model.Beneficiary;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "beneficiary-service")
public interface BeneficiaryRestClient {

    @CircuitBreaker(name = "beneficiary", fallbackMethod = "getDefaultBeneficiary")
    @GetMapping("/query/beneficiarys/beneficiary/{id}")
    Beneficiary getBeneficiaryById(@PathVariable("id") String id);

    default Beneficiary getDefaultBeneficiary(String id, Exception e) {
        System.out.println("Feign Error: " + e.getMessage());
        return new Beneficiary(id, "NoFristName", "NoLastName", "NoRib", PersonType.INDIVIDUAL);
    }
}