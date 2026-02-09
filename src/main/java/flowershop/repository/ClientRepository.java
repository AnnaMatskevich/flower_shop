package flowershop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import flowershop.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
