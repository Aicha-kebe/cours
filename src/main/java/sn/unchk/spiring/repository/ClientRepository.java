package sn.unchk.spiring.repository;
import sn.unchk.spiring.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClientRepository extends JpaRepository<Client, Long> {
    
}