package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.ModuleUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Course;
import ru.mephi.abondarenko.orm.lms.entities.Module;
import ru.mephi.abondarenko.orm.lms.repositories.CourseRepository;
import ru.mephi.abondarenko.orm.lms.repositories.ModuleRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class ModuleService {
    private final ModuleRepository moduleRepository;
    private final CourseRepository courseRepository;

    public Module create(ModuleUpsertRequest req) {
        Module m = new Module();
        apply(m, req);
        return moduleRepository.save(m);
    }

    @Transactional(readOnly = true)
    public Module get(Long id) {
        return moduleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Module not found: " + id));
    }

    public Module update(Long id, ModuleUpsertRequest req) {
        Module m = get(id);
        apply(m, req);
        return moduleRepository.save(m);
    }

    public void delete(Long id) {
        if (!moduleRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Module not found: " + id);
        }
        moduleRepository.deleteById(id);
    }

    private void apply(Module m, ModuleUpsertRequest req) {
        Course course = courseRepository.findById(req.courseId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Course not found: " + req.courseId()));

        m.setTitle(req.title());
        m.setOrderIndex(req.orderIndex());
        m.setDescription(req.description());
        m.setCourse(course);
    }
}
