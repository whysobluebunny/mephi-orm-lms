package ru.mephi.abondarenko.orm.lms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mephi.abondarenko.orm.lms.entities.Category;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);
}
