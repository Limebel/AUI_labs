package got.service;

import got.entity.CategoryRef;
import got.repository.CategoryRefRepository;
//import jakarta.transaction.Transactional;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryRefService {
    private final CategoryRefRepository categoryRepository;

    public CategoryRef save(CategoryRef house) {
        return categoryRepository.save(house);
    }

    public Optional<CategoryRef> findById(UUID id) {
        return categoryRepository.findById(id);
    }

    public CategoryRef findByName(String name) {
        return categoryRepository.findByName(name).orElse(null);
    }

    public List<CategoryRef> findAll() {
        return categoryRepository.findAll();
    }

    public void delete(CategoryRef category) {
        categoryRepository.delete(category);
    }

    @Transactional
    public boolean deleteById(UUID id) {
        Optional<CategoryRef> categoryOpt = findById(id);

        if (categoryOpt.isPresent()) {
            delete(categoryOpt.get());
            return true;
        }
        return false;
    }
}
