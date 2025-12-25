package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.QuestionUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Question;
import ru.mephi.abondarenko.orm.lms.entities.Quiz;
import ru.mephi.abondarenko.orm.lms.repositories.QuestionRepository;
import ru.mephi.abondarenko.orm.lms.repositories.QuizRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class QuestionService {
    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;

    public Question create(QuestionUpsertRequest req) {
        Question q = new Question();
        apply(q, req);
        return questionRepository.save(q);
    }

    @Transactional(readOnly = true)
    public Question get(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Question not found: " + id));
    }

    public Question update(Long id, QuestionUpsertRequest req) {
        Question q = get(id);
        apply(q, req);
        return questionRepository.save(q);
    }

    public void delete(Long id) {
        if (!questionRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Question not found: " + id);
        }
        questionRepository.deleteById(id);
    }

    private void apply(Question q, QuestionUpsertRequest req) {
        Quiz quiz = quizRepository.findById(req.quizId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Quiz not found: " + req.quizId()));

        q.setQuiz(quiz);
        q.setText(req.text());
        q.setType(req.type());
    }
}
