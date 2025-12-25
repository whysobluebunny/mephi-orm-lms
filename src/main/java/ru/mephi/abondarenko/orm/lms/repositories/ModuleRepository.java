package ru.mephi.abondarenko.orm.lms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mephi.abondarenko.orm.lms.entities.Module;

public interface ModuleRepository extends JpaRepository<Module, Long> {
}
