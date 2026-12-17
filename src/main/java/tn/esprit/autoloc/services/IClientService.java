package tn.esprit.autoloc.services;


import tn.esprit.autoloc.DTO.ClientRequestDto;
import tn.esprit.autoloc.DTO.ClientResponseDto;
import tn.esprit.autoloc.entities.Client;

import java.util.List;

public interface IClientService {
    ClientResponseDto ajouterClient(ClientRequestDto dto);
    Client modifierClient(Client client);
    List<Client> consulterClients();
    ClientResponseDto consulterClientById(Long idClient);
    void supprimerClient(Long idClient);

}
