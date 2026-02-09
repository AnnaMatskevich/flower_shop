package flowershop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import flowershop.entity.OrderItem;
import flowershop.entity.OrderItemId;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemId> {
}
