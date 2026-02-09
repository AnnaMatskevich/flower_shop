package flowershop.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import flowershop.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p JOIN p.category c WHERE " +
           "(:categoryCode IS NULL OR c.code = :categoryCode) AND " +
           "(:search IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT(CONCAT('%', :search), '%')))")
    Page<Product> findByCategoryAndSearch(@Param("categoryCode") String categoryCode,
                                          @Param("search") String search,
                                          Pageable pageable);
}
