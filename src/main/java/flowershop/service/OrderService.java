package flowershop.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import flowershop.entity.*;
import flowershop.repository.OrderRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;
    private final ClientService clientService;
    private final ProductService productService;

    public OrderService(OrderRepository orderRepository, ClientService clientService, ProductService productService) {
        this.orderRepository = orderRepository;
        this.clientService = clientService;
        this.productService = productService;
    }

    @Transactional(readOnly = true)
    public Page<Order> findByFilters(Long clientId, OrderStatus status, java.time.Instant dateFrom, java.time.Instant dateTo, Pageable pageable) {
        return orderRepository.findByFilters(clientId, status, dateFrom, dateTo, pageable);
    }

    @Transactional(readOnly = true)
    public Order getById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Заказ не найден: id=" + id));
    }

    @Transactional
    public Order create(Long clientId, String deliveryAddr, LocalDateTime deliveryDate, List<OrderItemRequest> items) {
        Client client = clientService.getById(clientId);
        Order order = new Order();
        order.setClient(client);
        order.setDeliveryAddr(deliveryAddr);
        order.setDeliveryDate(deliveryDate);
        order.setStatus(OrderStatus.NEW);
        order.setTotalAmount(BigDecimal.ZERO);
        order = orderRepository.save(order);

        BigDecimal total = BigDecimal.ZERO;
        for (OrderItemRequest req : items) {
            Product product = productService.getById(req.getProductId());
            if (product.getStockQty() < req.getQuantity()) {
                throw new IllegalArgumentException("Недостаточно товара на складе: " + product.getName());
            }
            BigDecimal unitPrice = product.getPrice();
            BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(req.getQuantity()));
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setProduct(product);
            oi.setQuantity(req.getQuantity());
            oi.setUnitPrice(unitPrice);
            oi.setSubtotal(subtotal);
            order.getItems().add(oi);
            total = total.add(subtotal);
        }
        order.setTotalAmount(total);
        order = orderRepository.save(order);
        log.info("Создан заказ: id={}, clientId={}, total={}", order.getId(), clientId, total);
        return order;
    }

    @Transactional
    public Order updateStatus(Long id, OrderStatus status) {
        Order order = getById(id);
        order.setStatus(status);
        order = orderRepository.save(order);
        log.info("Статус заказа обновлён: id={}, status={}", id, status);
        return order;
    }

    public static class OrderItemRequest {
        private Long productId;
        private Integer quantity;

        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }
}
