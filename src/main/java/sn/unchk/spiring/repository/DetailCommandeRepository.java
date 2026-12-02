package sn.unchk.spiring.repository;
import sn.unchk.spiring.entity.DetailCommande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetailCommandeRepository extends JpaRepository<DetailCommande, Long> {
    
}
