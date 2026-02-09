package flowershop.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import flowershop.entity.Category;
import flowershop.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService {

    private static final Logger log = LoggerFactory.getLogger(CategoryService.class);

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Category getById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Категория не найдена: id=" + id));
    }

    @Transactional
    public Category create(String name, String code) {
        Category c = new Category();
        c.setName(name);
        c.setCode(code);
        c = categoryRepository.save(c);
        log.info("Создана категория: id={}, code={}", c.getId(), c.getCode());
        return c;
    }

    @Transactional
    public Category update(Long id, String name, String code) {
        Category c = getById(id);
        c.setName(name);
        c.setCode(code);
        c = categoryRepository.save(c);
        log.info("Обновлена категория: id={}", id);
        return c;
    }

    @Transactional
    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new NotFoundException("Категория не найдена: id=" + id);
        }
        categoryRepository.deleteById(id);
        log.info("Удалена категория: id={}", id);
    }
}
