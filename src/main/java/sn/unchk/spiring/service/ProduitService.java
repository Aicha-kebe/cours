package sn.unchk.spiring.service;

import java.util.List;

import org.springframework.stereotype.Service;


import lombok.RequiredArgsConstructor;
import sn.unchk.spiring.dto.ProduitDTO;
import sn.unchk.spiring.entity.Produit;
import sn.unchk.spiring.repository.ProduitRepository;

@Service 
@RequiredArgsConstructor
public class ProduitService {
    private final ProduitRepository produitRepository;
    //Ajouter un produit
    
    // Ajouter un produit
    public Produit ajouterProduit(ProduitDTO dto) {
        Produit produit = new Produit();

        produit.setNom(dto.getNom());
        produit.setPrix(dto.getPrix());
        produit.setStock(dto.getStock());

        return produitRepository.save(produit);
    }
    // Afficher tous les produits
    public List<Produit> afficherProduits() {
        return produitRepository.findAll();
    }

    // Rechercher un produit par ID
    public Produit rechercherProduit(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
    }

    // Modifier un produit
    public Produit modifierProduit(Long id, ProduitDTO dto) {
        Produit produit = rechercherProduit(id);

        produit.setNom(dto.getNom());
        produit.setPrix(dto.getPrix());
        produit.setStock(dto.getStock());

        return produitRepository.save(produit);
    }

    // Supprimer un produit
    public void supprimerProduit(Long id) {
        Produit produit = rechercherProduit(id);
        produitRepository.delete(produit);
    }
}




