package sn.unchk.spiring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import sn.unchk.spiring.dto.ProduitDTO;
import sn.unchk.spiring.entity.Produit;
import sn.unchk.spiring.service.ProduitService;

@RestController
@RequestMapping("/produits")
@RequiredArgsConstructor 

public class ProduitController {
    private final ProduitService produitService;
    // Ajouter un produit
    @PostMapping
    public Produit ajouterProduit(@RequestBody ProduitDTO dto) {
        return produitService.ajouterProduit(dto);
    }
    // Afficher les produits
    @GetMapping
    public List<Produit> afficherProduits() {
        return produitService.afficherProduits();
    }
     // Rechercher un produit 
    @GetMapping("/{id}")
    public Produit rechercherProduit(@PathVariable Long id) {
        return produitService.rechercherProduit(id);
    }
    // Modifier un produit
    @PutMapping("/{id}")
    public Produit modifierProduit(@PathVariable Long id, @RequestBody ProduitDTO dto) {
        return produitService.modifierProduit(id, dto);
    }
     // Supprimer un produit 
    @DeleteMapping("/{id}")
    public void supprimerProduit(@PathVariable Long id) {
        produitService.supprimerProduit(id);
    }
}
