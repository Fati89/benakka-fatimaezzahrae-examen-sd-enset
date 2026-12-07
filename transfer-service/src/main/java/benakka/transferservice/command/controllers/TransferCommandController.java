package benakka.transferservice.command.controllers;

import benakka.transferservice.command.commands.AddTransferCommand;
import benakka.transferservice.command.dto.AddNewTransferRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/transfers")
public class TransferCommandController {

    private CommandGateway commandGateway;
    private EventStore eventStore;
    public TransferCommandController(CommandGateway commandGateway, EventStore eventStore){
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewTransfer(@RequestBody AddNewTransferRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new AddTransferCommand(
                UUID.randomUUID().toString().toString(),
                request.beneficiaryId(),
                request.debitAccountRib(),
                request.amount(),
                request.description(),
                request.date(),
                request.type(),
                request.status()
        ));
        return response;
    }

    @GetMapping("/events/{transferId}")
    public Stream eventStore(@PathVariable String transferId){
        return eventStore.readEvents(transferId).asStream();
    }

}
