package re.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.com.model.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
