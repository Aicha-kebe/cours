package sn.unchk.spiring.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sn.unchk.spiring.dto.DetailCommandeDTO;
import sn.unchk.spiring.entity.Commande;
import sn.unchk.spiring.entity.DetailCommande;
import sn.unchk.spiring.entity.Produit;
import sn.unchk.spiring.repository.CommandeRepository;
import sn.unchk.spiring.repository.DetailCommandeRepository;
import sn.unchk.spiring.repository.ProduitRepository;

@Service 
@RequiredArgsConstructor
public class DetailCommandeService {
    
private final DetailCommandeRepository detailCommandeRepository;
private final CommandeRepository commandeRepository;
private final ProduitRepository produitRepository;

    // Ajouter un détail de commande
    public DetailCommande ajouterDetailCommande(DetailCommandeDTO dto) {

        Commande commande = commandeRepository.findById(dto.getCommandeId())
          .orElseThrow(() -> new RuntimeException("Commande introuvable"));

        Produit produit = produitRepository.findById(dto.getProduitId())
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        DetailCommande detailCommande = new DetailCommande();
        detailCommande.setQuantite(dto.getQuantite());
        detailCommande.setPrix(dto.getPrix());
        detailCommande.setProduit(produit);
        detailCommande.setCommande(commande);

        return detailCommandeRepository.save(detailCommande);
    }

    // Afficher tous les détails de commande
    public List<DetailCommande> afficherDetailsCommandes() {
        return detailCommandeRepository.findAll();
    }

    // Rechercher un détail de commande
    public DetailCommande rechercherDetailCommande(Long id) {
        return detailCommandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Détail de commande introuvable"));
    }

    // Modifier un détail de commande
    public DetailCommande modifierDetailCommande(Long id, DetailCommandeDTO dto) {
        DetailCommande detailCommande = rechercherDetailCommande(id);

       Commande commande = commandeRepository.findById(dto.getCommandeId())
          .orElseThrow(() -> new RuntimeException("Commande introuvable"));

        Produit produit = produitRepository.findById(dto.getProduitId())
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        detailCommande.setQuantite(dto.getQuantite());
        detailCommande.setPrix(dto.getPrix());
        detailCommande.setProduit(produit);
        detailCommande.setCommande(commande);

        return detailCommandeRepository.save(detailCommande);
    }

    // Supprimer un détail de commande
    public void supprimerDetailCommande(Long id) {
        DetailCommande detailCommande = rechercherDetailCommande(id);
        detailCommandeRepository.delete(detailCommande);
    }
}
