package sukhov.danila.domain.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sukhov.danila.AuditAction;
import sukhov.danila.UserContext;
import sukhov.danila.domain.entities.BrandEntity;
import sukhov.danila.domain.entities.UserEntity;
import sukhov.danila.domain.exceptions.AlreadyExistsException;
import sukhov.danila.domain.repositories.BrandRepository;
import sukhov.danila.dtos.BrandDTO;
import sukhov.danila.mappers.BrandMapper;

@Transactional
@Service
public class BrandService {
    private final BrandRepository brandRepository;

    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @AuditAction("Создал бренд")
    public BrandDTO createBrand(String name, UserEntity currentUser) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название бренда обязательно");
        }
        if (brandRepository.findByName(name).isPresent()) {
            throw new AlreadyExistsException("Бренд '" + name + "' уже существует");
        }

        BrandEntity brand = BrandEntity.builder()
                .name(name)
                .userOwnerId(currentUser.getId())
                .build();

        BrandEntity saved = brandRepository.save(brand);
        return BrandMapper.INSTANCE.toDto(saved);
    }
    @AuditAction("Выполнил поиск всех брендов")
    public java.util.List<BrandDTO> findAllBrands() {
        return brandRepository.findAll().stream()
                .map(BrandMapper.INSTANCE::toDto)
                .collect(java.util.stream.Collectors.toList());
    }

}
