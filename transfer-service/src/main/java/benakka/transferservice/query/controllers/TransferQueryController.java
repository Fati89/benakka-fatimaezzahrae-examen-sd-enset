package benakka.transferservice.query.controllers;

import benakka.transferservice.query.entities.Transfer;
import benakka.transferservice.query.queries.GetAllTransfersQuery;
import benakka.transferservice.query.queries.GetTransferQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/transfers")
@CrossOrigin(origins = "http://localhost:4200")
public class TransferQueryController {
    private QueryGateway queryGateway;

    public TransferQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Transfer>> getAllTransfer(){
        CompletableFuture<List<Transfer>> response = queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(Transfer.class));
        return response;
    }

    @GetMapping("/transfer/{transferId}")
    public CompletableFuture<Transfer> getTransferStatement(@PathVariable String transferId) {
        return queryGateway.query(
                new GetTransferQuery(transferId),
                ResponseTypes.instanceOf(Transfer.class));
    }
}

