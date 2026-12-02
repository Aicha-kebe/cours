package sn.unchk.spiring.repository;
import sn.unchk.spiring.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    
}
