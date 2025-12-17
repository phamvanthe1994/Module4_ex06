package re.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.com.model.dto.category.CategoryRequestDTO;
import re.com.model.dto.category.CategoryResponseDTO;
import re.com.model.dto.category.ResponseWrapper;
import re.com.service.CategoryService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public ResponseEntity<?> findAll() {
        List<CategoryResponseDTO> categoryResponseDTOS = categoryService.findAll();

        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .message("Success")
                        .code(200)
                        .data(categoryResponseDTOS)
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody CategoryRequestDTO categoryRequestDTO) {
        CategoryResponseDTO categoryResponseDTO = categoryService.saveCategory(categoryRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ResponseWrapper.builder()
                        .message("Success")
                        .code(HttpStatus.CREATED.value())
                        .data(categoryResponseDTO)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CategoryRequestDTO categoryRequestDTO) {
        CategoryResponseDTO categoryResponseDTO = categoryService.updateCategory(categoryRequestDTO, id);
        return ResponseEntity.status(HttpStatus.OK).body(
                ResponseWrapper.builder()
                        .message("Success update category")
                        .code(HttpStatus.OK.value())
                        .data(categoryResponseDTO)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        CategoryResponseDTO categoryResponseDTO = categoryService.findCategoryById(id);
        return ResponseEntity.status(HttpStatus.OK).body(
                ResponseWrapper.builder()
                        .message("Success")
                        .code(HttpStatus.OK.value())
                        .data(categoryResponseDTO)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
                ResponseWrapper.builder()
                        .message("Success")
                        .code(HttpStatus.NO_CONTENT.value())
                        .data(null)
                        .build()
        );
    }
}
