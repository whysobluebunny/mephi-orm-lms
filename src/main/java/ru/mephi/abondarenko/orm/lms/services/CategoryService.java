package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.entities.Category;
import ru.mephi.abondarenko.orm.lms.repositories.CategoryRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public Category create(Category category) {
        category.setId(null);
        return categoryRepository.save(category);
    }

    @Transactional(readOnly = true)
    public Category get(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Category not found: " + id));
    }

    public Category update(Long id, Category patch) {
        Category c = get(id);
        c.setName(patch.getName());
        return categoryRepository.save(c);
    }

    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Category not found: " + id);
        }
        categoryRepository.deleteById(id);
    }
}
