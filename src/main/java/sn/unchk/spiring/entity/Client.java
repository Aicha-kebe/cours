package sn.unchk.spiring.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity 
@NoArgsConstructor 
@Getter 
@Setter 
@Table(name = "client")

public class Client {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(length = 150)
    private Long id;
    private String nom;
    private String prenom;
    @Column (unique = true,nullable=false)
    private String email;

    @OneToMany (mappedBy = "client")
    private List<Commande> commandes = new ArrayList<>();

}



