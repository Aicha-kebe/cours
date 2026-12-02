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
import sn.unchk.spiring.dto.CommandeDTO;
import sn.unchk.spiring.entity.Commande;
import sn.unchk.spiring.service.CommandeService;

@RestController
@RequestMapping("/commandes")
@RequiredArgsConstructor 
public class CommandeController {
    private final CommandeService commandeService;
    // Ajouter une commande
    @PostMapping
    public Commande ajouterCommande(@RequestBody CommandeDTO dto) {
        return commandeService.ajouterCommande(dto);
        }
        // Afficher les commandes
    @GetMapping
    public List<Commande> afficherCommandes() {
        return commandeService.afficherCommandes(); 
    }
    // Rechercher une commande
    @GetMapping("/{id}")
    public Commande rechercherCommande(@PathVariable Long id) {
        return commandeService.rechercherCommande(id);  
    }
    //Modifier une commande
    @PutMapping("/{id}")
    public Commande modifierCommande(@PathVariable Long id, @RequestBody CommandeDTO dto) {
        return commandeService.modifierCommande(id, dto);
    }
    // Supprimer une commande
    @DeleteMapping("/{id}")
    public void supprimerCommande(@PathVariable Long id) {
        commandeService.supprimerCommande(id); 
    } 

        
}