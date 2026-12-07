package benakka.beneficiaryservice.command.dto;

import benakka.beneficiaryservice.command.enums.PersonType;

public record AddNewBeneficiaryRequestDTO(String firstName, String lastName, String rib, PersonType personType){
}