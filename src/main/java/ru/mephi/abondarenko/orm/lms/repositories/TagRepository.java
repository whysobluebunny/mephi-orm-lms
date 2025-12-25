package ru.mephi.abondarenko.orm.lms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mephi.abondarenko.orm.lms.entities.Tag;

import java.util.Optional;

public interface TagRepository extends JpaRepository<Tag, Long> {
    Optional<Tag> findByName(String name);
}
