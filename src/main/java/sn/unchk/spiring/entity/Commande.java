package sn.unchk.spiring.entity;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
@Entity 
@NoArgsConstructor 
@Getter 
@Setter 


public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dateCommande;
    @ManyToOne(fetch= FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;
    @OneToMany (mappedBy = "commande")
    private List<DetailCommande> details = new ArrayList<>();
}
