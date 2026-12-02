package sn.unchk.spiring.dto;

import lombok.Data;

@Data 
public class DetailCommandeDTO {
    private int quantite;
    private double prix;
    private Long produitId;
    private Long commandeId;
    
}
