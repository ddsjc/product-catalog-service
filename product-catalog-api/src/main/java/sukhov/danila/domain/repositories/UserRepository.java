package sukhov.danila.domain.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sukhov.danila.domain.entities.UserEntity;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity save (UserEntity user);
    Optional<UserEntity> findById (Long userId);
    Optional<UserEntity> findByUsername(String username);
    List<UserEntity> findAll();
    void deleteUserById(Long id);
}
