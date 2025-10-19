package pe.com.eshsdev.redispoc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.com.eshsdev.redispoc.model.Category;
import pe.com.eshsdev.redispoc.service.CategoryService;

// Basic controller setup
// Not use or consider this as good practice
@RestController
@RequestMapping("/api/app")
@RequiredArgsConstructor
public class AppController {
  private final CategoryService categoryService;

  @PostMapping("/category")
  public String createCategory(@RequestBody Category category) {
    return categoryService.saveCategory(category);
  }

  @GetMapping("/category/{id}")
  public Category getCategory(@PathVariable String id) {
    return categoryService.getCategory(id);
  }
}
