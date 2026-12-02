package sn.unchk.spiring.dto;

import java.time.LocalDate;

import lombok.Data;

@Data 
public class CommandeDTO {
    private LocalDate dateCommande;
    private Long clientId;
}
