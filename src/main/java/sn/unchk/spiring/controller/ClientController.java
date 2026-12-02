package sn.unchk.spiring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import sn.unchk.spiring.dto.ClientDTO;
import sn.unchk.spiring.entity.Client;
import sn.unchk.spiring.service.ClientService;

//Declare un controller API REST pour gérer les clients
@RestController
//L'adresse de base pour toutes les requêtes liées aux clients
@RequestMapping("/clients")
@RequiredArgsConstructor 

public class ClientController {
    private final ClientService clientService;
     // Ajouter un client
    @PostMapping
    public Client ajouterClient(@RequestBody ClientDTO dto) {
        return clientService.ajouterClient(dto);
    }
     // Afficher un client
    @GetMapping
    public List<Client> afficherClients() {
        return clientService.afficherClients();
    }
    // Rechercher un client par son ID
    @GetMapping("/{id}")
    public Client rechercherClientParId(@PathVariable Long id) {
        return clientService.rechercherClient(id);
    }
    // modifier un client
    @PostMapping("/{id}")
    public Client modifierClient(@PathVariable Long id, @RequestBody ClientDTO dto) {
        return clientService.modifierClient(id, dto);
    }
    // supprimer un client
    @PostMapping("/supprimer/{id}")
    public void supprimerClient(@PathVariable Long id) {
        clientService.supprimerClient(id); 
        } 

}
