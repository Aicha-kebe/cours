package sn.unchk.spiring.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sn.unchk.spiring.dto.CommandeDTO;
import sn.unchk.spiring.entity.Client;
import sn.unchk.spiring.entity.Commande;
import sn.unchk.spiring.repository.ClientRepository;
import sn.unchk.spiring.repository.CommandeRepository;

@Service 
@RequiredArgsConstructor 
public class CommandeService {
    private final CommandeRepository commandeRepository;
    private final ClientRepository clientRepository;
    // Ajouter une commande
    public Commande ajouterCommande(CommandeDTO dto) {
        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new RuntimeException("Client introuvable"));

        Commande commande = new Commande();
        commande.setDateCommande(dto.getDateCommande());
        commande.setClient(client);

        return commandeRepository.save(commande);
    }

    // Afficher toutes les commandes
    public List<Commande> afficherCommandes() {
        return commandeRepository.findAll();
    }

    // Rechercher une commande
    public Commande rechercherCommande(Long id) {
        return commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande introuvable"));
    }

    // Modifier une commande
    public Commande modifierCommande(Long id, CommandeDTO dto) {
        Commande commande = rechercherCommande(id);

        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new RuntimeException("Client introuvable"));

        commande.setDateCommande(dto.getDateCommande());
        commande.setClient(client);

        return commandeRepository.save(commande);
    }

    // Supprimer une commande
    public void supprimerCommande(Long id) {
        Commande commande = rechercherCommande(id);
        commandeRepository.delete(commande);
    }
}
