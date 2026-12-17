
package tn.esprit.autoloc.controllers;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.DTO.ClientRequestDto;
import tn.esprit.autoloc.DTO.ClientResponseDto;
import tn.esprit.autoloc.entities.Client;
import tn.esprit.autoloc.services.IClientService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/clients")
public class ClientController {

    private final IClientService clientService;

    @PostMapping
    public ResponseEntity<ClientResponseDto> ajouterClient(
            @Valid @RequestBody ClientRequestDto dto) {

        ClientResponseDto response = clientService.ajouterClient(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientResponseDto> consulterClientById(
            @PathVariable Long id) {

        ClientResponseDto response = clientService.consulterClientById(id);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }
    @PutMapping
    public Client modifierClient(@RequestBody Client client) {
        return clientService.modifierClient(client);
    }
    @GetMapping
    public List<Client> consulterClients() {
        return clientService.consulterClients();
    }
    @DeleteMapping("/{idClient}")
    public void supprimerClients(@PathVariable Long idClient) {
        clientService.supprimerClient(idClient);
    }
}
