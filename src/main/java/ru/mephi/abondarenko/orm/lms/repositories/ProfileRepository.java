package ru.mephi.abondarenko.orm.lms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mephi.abondarenko.orm.lms.entities.Profile;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
    Optional<Profile> findByUserId(Long userId);
}
