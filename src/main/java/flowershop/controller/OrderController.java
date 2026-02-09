package flowershop.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import flowershop.entity.Order;
import flowershop.entity.OrderStatus;
import flowershop.service.OrderService;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/api/orders", produces = MediaType.APPLICATION_JSON_VALUE)
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public Page<Order> list(
            @RequestParam(required = false) Long clientId,
            @RequestParam(required = false) OrderStatus status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant dateTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return orderService.findByFilters(clientId, status, dateFrom, dateTo, PageRequest.of(page, size));
    }

    @GetMapping("/{id}")
    public Order get(@PathVariable Long id) {
        return orderService.getById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Order create(@RequestBody CreateOrderRequest request) {
        List<OrderService.OrderItemRequest> items = request.getItems() == null ? List.of() : request.getItems().stream()
                .map(m -> {
                    OrderService.OrderItemRequest oi = new OrderService.OrderItemRequest();
                    oi.setProductId(m.get("productId") != null ? Long.valueOf(m.get("productId").toString()) : null);
                    oi.setQuantity(m.get("quantity") != null ? ((Number) m.get("quantity")).intValue() : null);
                    return oi;
                })
                .collect(Collectors.toList());
        LocalDateTime deliveryDate = null;
        if (request.getDeliveryDate() != null) {
            String s = request.getDeliveryDate().toString().replace("Z", "");
            deliveryDate = s.length() > 19 ? LocalDateTime.parse(s.substring(0, 19)) : LocalDateTime.parse(s);
        }
        return orderService.create(
                request.getClientId(),
                request.getDeliveryAddr() != null ? request.getDeliveryAddr() : "",
                deliveryDate,
                items
        );
    }

    @PatchMapping(value = "/{id}/status", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Order updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String statusStr = body != null ? body.get("status") : null;
        if (statusStr == null || statusStr.isBlank()) {
            throw new IllegalArgumentException("status обязателен");
        }
        OrderStatus status = OrderStatus.valueOf(statusStr.trim().toUpperCase());
        return orderService.updateStatus(id, status);
    }

    public static class CreateOrderRequest {
        private Long clientId;
        private String deliveryAddr;
        private Object deliveryDate;
        private List<Map<String, Object>> items;

        public Long getClientId() { return clientId; }
        public void setClientId(Long clientId) { this.clientId = clientId; }
        public String getDeliveryAddr() { return deliveryAddr; }
        public void setDeliveryAddr(String deliveryAddr) { this.deliveryAddr = deliveryAddr; }
        public Object getDeliveryDate() { return deliveryDate; }
        public void setDeliveryDate(Object deliveryDate) { this.deliveryDate = deliveryDate; }
        public List<Map<String, Object>> getItems() { return items; }
        public void setItems(List<Map<String, Object>> items) { this.items = items; }
    }
}
