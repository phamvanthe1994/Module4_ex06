package re.com.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.com.model.dto.category.CategoryRequestDTO;
import re.com.model.dto.category.CategoryResponseDTO;
import re.com.model.entity.Category;
import re.com.repository.CategoryRepository;
import re.com.service.CategoryService;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImp implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<CategoryResponseDTO> findAll() {
        List<Category> categories = categoryRepository.findAll();
        List<CategoryResponseDTO> categoryResponseDTOS = new ArrayList<>();
        categoryResponseDTOS = categories.stream()
                .map(category -> CategoryResponseDTO.builder()
                        .id(category.getId())
                        .categoryName(category.getCategoryName())
                        .status(category.isStatus()).build())
                .toList();
        return categoryResponseDTOS;
    }

    @Override
    public CategoryResponseDTO saveCategory(CategoryRequestDTO categoryRequestDTO) {
        // convert từ DTO --> entity
        // chuyển từ requestDTO về entity
        Category category = Category.builder()
                .categoryName(categoryRequestDTO.getCategoryName())
                .status(categoryRequestDTO.isStatus())
                .build();
        // Lưu entity vào database
        Category savedCategory = categoryRepository.save(category);

        // Trả về phản hồi cho đội font end nên phải chuyển từ entity ---> responseDTON
        return CategoryResponseDTO.builder()
                .id(savedCategory.getId())
                .categoryName(savedCategory.getCategoryName())
                .status(savedCategory.isStatus())
                .build();
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);

    }

    @Override
    public CategoryResponseDTO findCategoryById(Long id) {
        Category category = categoryRepository.findById(id).orElse(null);
        return CategoryResponseDTO.builder()
                .id(category.getId())
                .categoryName(category.getCategoryName())
                .status(category.isStatus())
                .build();
    }

    @Override
    public CategoryResponseDTO updateCategory(CategoryRequestDTO categoryRequestDTO, Long id) {
        // convert từ DTO --> entity
        // chuyển từ requestDTO về entity
        Category category = Category.builder()
                .id(id)
                .categoryName(categoryRequestDTO.getCategoryName())
                .status(categoryRequestDTO.isStatus())
                .build();
        // Lưu entity vào database
        Category savedCategory = categoryRepository.save(category);

        // Trả về phản hồi cho đội font end nên phải chuyển từ entity ---> responseDTON
        return CategoryResponseDTO.builder()
                .id(savedCategory.getId())
                .categoryName(savedCategory.getCategoryName())
                .status(savedCategory.isStatus())
                .build();
    }
}
