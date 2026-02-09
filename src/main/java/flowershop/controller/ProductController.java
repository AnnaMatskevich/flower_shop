package flowershop.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import flowershop.entity.Product;
import flowershop.service.ProductService;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping(value = "/api/products", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Page<Product> list(
            @RequestParam(required = false) String categoryCode,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return productService.findByFilters(categoryCode, search, PageRequest.of(page, size));
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return productService.getById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Product create(@RequestBody Map<String, Object> body) {
        return productService.create(
                (String) body.get("name"),
                body.get("categoryId") != null ? Long.valueOf(body.get("categoryId").toString()) : null,
                body.get("price") != null ? new BigDecimal(body.get("price").toString()) : null,
                body.get("stockQty") != null ? ((Number) body.get("stockQty")).intValue() : null,
                (String) body.get("descr")
        );
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Product update(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return productService.update(
                id,
                (String) body.get("name"),
                body.get("categoryId") != null ? Long.valueOf(body.get("categoryId").toString()) : null,
                body.get("price") != null ? new BigDecimal(body.get("price").toString()) : null,
                body.get("stockQty") != null ? ((Number) body.get("stockQty")).intValue() : null,
                (String) body.get("descr")
        );
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}
