package flowershop.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import flowershop.entity.Category;
import flowershop.service.CategoryService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/api/categories", produces = MediaType.APPLICATION_JSON_VALUE)
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<Category> list() {
        return categoryService.findAll();
    }

    @GetMapping("/{id}")
    public Category get(@PathVariable Long id) {
        return categoryService.getById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Category create(@RequestBody Map<String, String> body) {
        return categoryService.create(
                body.get("name"),
                body.get("code")
        );
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Category update(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return categoryService.update(id, body.get("name"), body.get("code"));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        categoryService.delete(id);
    }
}
