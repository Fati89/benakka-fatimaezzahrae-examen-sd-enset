package benakka.beneficiaryservice.command.controllers;

import benakka.beneficiaryservice.command.commands.AddBeneficiaryCommand;
import benakka.beneficiaryservice.command.dto.AddNewBeneficiaryRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;
import org.axonframework.eventsourcing.eventstore.EventStore;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/beneficiarys")
public class BeneficiaryCommandController {

    private CommandGateway commandGateway;
    private EventStore eventStore;
    public BeneficiaryCommandController(CommandGateway commandGateway, EventStore eventStore){
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewBeneficiary(@RequestBody AddNewBeneficiaryRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new AddBeneficiaryCommand(
                UUID.randomUUID().toString().toString(),
                request.firstName(),
                request.lastName(),
                request.rib(),
                request.personType()
        ));
        return response;
    }

    @GetMapping("/events/{beneficiaryId}")
    public Stream eventStore(@PathVariable String beneficiaryId){
        return eventStore.readEvents(beneficiaryId).asStream();
    }

}
