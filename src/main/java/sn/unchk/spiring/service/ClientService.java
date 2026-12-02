package sn.unchk.spiring.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sn.unchk.spiring.entity.Client;
import sn.unchk.spiring.repository.ClientRepository;
import sn.unchk.spiring.dto.ClientDTO;

@Service 
@RequiredArgsConstructor 
public class ClientService {
    private final ClientRepository clientRepository;
     // Ajouter un client
    public Client ajouterClient(ClientDTO dto) {
        Client client = new Client();
        client.setPrenom(dto.getPrenom());
        client.setNom(dto.getNom());
        client.setEmail(dto.getEmail());

        return clientRepository.save(client);
    }
   // Afficher tous les clients
    public List<Client> afficherClients() {
        return clientRepository.findAll();
    }
    // Rechercher un client
    public Client rechercherClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));
    }

    // Modifier un client
    public Client modifierClient(Long id, ClientDTO dto) {
        Client client = rechercherClient(id);

        client.setPrenom(dto.getPrenom());
        client.setNom(dto.getNom());
        client.setEmail(dto.getEmail());

        return clientRepository.save(client);
    }

    // Supprimer un client
    public void supprimerClient(Long id) {
        Client client = rechercherClient(id);
        clientRepository.delete(client);
    }

}
