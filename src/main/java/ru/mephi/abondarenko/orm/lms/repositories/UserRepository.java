package ru.mephi.abondarenko.orm.lms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mephi.abondarenko.orm.lms.entities.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
