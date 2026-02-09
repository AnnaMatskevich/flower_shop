package flowershop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import flowershop.entity.Category;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByCode(String code);
}
