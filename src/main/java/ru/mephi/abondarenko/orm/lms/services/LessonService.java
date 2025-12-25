package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.LessonUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Lesson;
import ru.mephi.abondarenko.orm.lms.entities.Module;
import ru.mephi.abondarenko.orm.lms.repositories.LessonRepository;
import ru.mephi.abondarenko.orm.lms.repositories.ModuleRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class LessonService {
    private final LessonRepository lessonRepository;
    private final ModuleRepository moduleRepository;

    public Lesson create(LessonUpsertRequest req) {
        Lesson l = new Lesson();
        apply(l, req);
        return lessonRepository.save(l);
    }

    @Transactional(readOnly = true)
    public Lesson get(Long id) {
        return lessonRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Lesson not found: " + id));
    }

    public Lesson update(Long id, LessonUpsertRequest req) {
        Lesson l = get(id);
        apply(l, req);
        return lessonRepository.save(l);
    }

    public void delete(Long id) {
        if (!lessonRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Lesson not found: " + id);
        }
        lessonRepository.deleteById(id);
    }

    private void apply(Lesson l, LessonUpsertRequest req) {
        Module module = moduleRepository.findById(req.moduleId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Module not found: " + req.moduleId()));

        l.setTitle(req.title());
        l.setContent(req.content());
        l.setVideoUrl(req.videoUrl());
        l.setModule(module);
    }
}
