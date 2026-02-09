package flowershop.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import flowershop.entity.Order;
import flowershop.entity.OrderStatus;

import java.time.Instant;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT o FROM Order o WHERE " +
           "(:clientId IS NULL OR o.client.id = :clientId) AND " +
           "(:status IS NULL OR o.status = :status) AND " +
           "(:dateFrom IS NULL OR o.orderDate >= :dateFrom) AND " +
           "(:dateTo IS NULL OR o.orderDate <= :dateTo)")
    Page<Order> findByFilters(@Param("clientId") Long clientId,
                              @Param("status") OrderStatus status,
                              @Param("dateFrom") Instant dateFrom,
                              @Param("dateTo") Instant dateTo,
                              Pageable pageable);
}
