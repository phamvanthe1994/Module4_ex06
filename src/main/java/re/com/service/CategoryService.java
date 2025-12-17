package re.com.service;

import re.com.model.dto.category.CategoryRequestDTO;
import re.com.model.dto.category.CategoryResponseDTO;

import java.util.List;

public interface CategoryService {
    List<CategoryResponseDTO> findAll();

    CategoryResponseDTO saveCategory(CategoryRequestDTO categoryRequestDTO);

    void deleteCategory(Long id);

    CategoryResponseDTO findCategoryById(Long id);

    CategoryResponseDTO updateCategory(CategoryRequestDTO categoryRequestDTO, Long id);
}
