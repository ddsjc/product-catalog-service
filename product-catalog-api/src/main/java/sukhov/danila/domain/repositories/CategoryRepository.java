package sukhov.danila.domain.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sukhov.danila.domain.entities.CategoryEntity;

import java.util.List;
import java.util.Optional;
@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {
    CategoryEntity save (CategoryEntity category);
    Optional<CategoryEntity> findById (Long categoryId);
    Optional<CategoryEntity> findByName (String categoryName);
    List<CategoryEntity> findAll();
    void deleteCategoryByName(String categoryName);
    void deleteCategoryById(Long categoryId);
}
