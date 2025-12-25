package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.AssignmentUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Assignment;
import ru.mephi.abondarenko.orm.lms.entities.Lesson;
import ru.mephi.abondarenko.orm.lms.repositories.AssignmentRepository;
import ru.mephi.abondarenko.orm.lms.repositories.LessonRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class AssignmentService {
    private final AssignmentRepository assignmentRepository;
    private final LessonRepository lessonRepository;

    public Assignment create(AssignmentUpsertRequest req) {
        Assignment a = new Assignment();
        apply(a, req);
        return assignmentRepository.save(a);
    }

    @Transactional(readOnly = true)
    public Assignment get(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Assignment not found: " + id));
    }

    public Assignment update(Long id, AssignmentUpsertRequest req) {
        Assignment a = get(id);
        apply(a, req);
        return assignmentRepository.save(a);
    }

    public void delete(Long id) {
        if (!assignmentRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Assignment not found: " + id);
        }
        assignmentRepository.deleteById(id);
    }

    private void apply(Assignment a, AssignmentUpsertRequest req) {
        Lesson lesson = lessonRepository.findById(req.lessonId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Lesson not found: " + req.lessonId()));

        a.setLesson(lesson);
        a.setTitle(req.title());
        a.setDescription(req.description());
        a.setDueDate(req.dueDate());
        if (req.maxScore() != null) {
            a.setMaxScore(req.maxScore());
        }
    }
}
