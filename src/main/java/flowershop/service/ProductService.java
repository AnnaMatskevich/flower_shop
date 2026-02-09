package flowershop.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import flowershop.entity.Category;
import flowershop.entity.Product;
import flowershop.repository.ProductRepository;

import java.math.BigDecimal;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public ProductService(ProductRepository productRepository, CategoryService categoryService) {
        this.productRepository = productRepository;
        this.categoryService = categoryService;
    }

    @Transactional(readOnly = true)
    public Page<Product> findByFilters(String categoryCode, String search, Pageable pageable) {
        return productRepository.findByCategoryAndSearch(categoryCode, search == null || search.isBlank() ? null : search.trim(), pageable);
    }

    @Transactional(readOnly = true)
    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Товар не найден: id=" + id));
    }

    @Transactional
    public Product create(String name, Long categoryId, BigDecimal price, Integer stockQty, String descr) {
        Category cat = categoryService.getById(categoryId);
        Product p = new Product();
        p.setName(name);
        p.setCategory(cat);
        p.setPrice(price != null ? price : BigDecimal.ZERO);
        p.setStockQty(stockQty != null ? stockQty : 0);
        p.setDescr(descr);
        p = productRepository.save(p);
        log.info("Создан товар: id={}, name={}", p.getId(), p.getName());
        return p;
    }

    @Transactional
    public Product update(Long id, String name, Long categoryId, BigDecimal price, Integer stockQty, String descr) {
        Product p = getById(id);
        p.setName(name);
        if (categoryId != null) {
            p.setCategory(categoryService.getById(categoryId));
        }
        if (price != null) p.setPrice(price);
        if (stockQty != null) p.setStockQty(stockQty);
        p.setDescr(descr);
        p = productRepository.save(p);
        log.info("Обновлён товар: id={}", id);
        return p;
    }

    @Transactional
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new NotFoundException("Товар не найден: id=" + id);
        }
        productRepository.deleteById(id);
        log.info("Удалён товар: id={}", id);
    }
}
