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
import sn.unchk.spiring.dto.DetailCommandeDTO;
import sn.unchk.spiring.entity.DetailCommande;
import sn.unchk.spiring.service.DetailCommandeService;

@RestController 
@RequestMapping("/detailcommandes")
@RequiredArgsConstructor 

public class DetailCommandeController {
    private final DetailCommandeService detailCommandeService;
    // Ajouter un détail de commande
    @PostMapping
       public DetailCommande ajouterDetailCommande(
            @RequestBody DetailCommandeDTO dto) {
        return detailCommandeService.ajouterDetailCommande(dto);
    }
    // afficher tous les détails de commande
    @GetMapping
    public List<DetailCommande> afficherDetailsCommandes() {
        return detailCommandeService.afficherDetailsCommandes();
    }
     // rechercher un détail de commande par son ID
    @GetMapping("/{id}")
    public DetailCommande rechercherDetailCommande(@PathVariable Long id) {
        return detailCommandeService.rechercherDetailCommande(id);
    }
   
    // modifier un détail de commande
    @PutMapping("/{id}")
    public DetailCommande modifierDetailCommande(@PathVariable Long id, @RequestBody DetailCommandeDTO dto) {
        return detailCommandeService.modifierDetailCommande(id, dto);
    }           
    //Supprimer un détail de commande
    @DeleteMapping ("/supprimer/{id}")
    public void supprimerDetailCommande(@PathVariable Long id) {
        detailCommandeService.supprimerDetailCommande(id);
    }  
}
