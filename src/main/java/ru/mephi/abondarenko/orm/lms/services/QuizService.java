package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.QuizUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Module;
import ru.mephi.abondarenko.orm.lms.entities.Quiz;
import ru.mephi.abondarenko.orm.lms.repositories.ModuleRepository;
import ru.mephi.abondarenko.orm.lms.repositories.QuizRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class QuizService {
    private final QuizRepository quizRepository;
    private final ModuleRepository moduleRepository;

    public Quiz create(QuizUpsertRequest req) {
        Quiz q = new Quiz();
        apply(q, req);
        return quizRepository.save(q);
    }

    @Transactional(readOnly = true)
    public Quiz get(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Quiz not found: " + id));
    }

    public Quiz update(Long id, QuizUpsertRequest req) {
        Quiz q = get(id);
        apply(q, req);
        return quizRepository.save(q);
    }

    public void delete(Long id) {
        if (!quizRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Quiz not found: " + id);
        }
        quizRepository.deleteById(id);
    }

    private void apply(Quiz q, QuizUpsertRequest req) {
        Module module = moduleRepository.findById(req.moduleId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Module not found: " + req.moduleId()));

        q.setTitle(req.title());
        q.setTimeLimit(req.timeLimit());
        q.setModule(module);
    }
}
