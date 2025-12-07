package sukhov.danila.domain.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sukhov.danila.domain.entities.ProductEntity;

import java.util.List;
import java.util.Optional;
@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    ProductEntity save(ProductEntity product);
    Optional<ProductEntity> findById(Long id);
    Optional<ProductEntity> findByName(String name);
    List<ProductEntity> findAll();
    void deleteById(Long id);
}
