package sn.unchk.spiring.repository;

  
import sn.unchk.spiring.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CommandeRepository extends JpaRepository<Commande, Long> {
}