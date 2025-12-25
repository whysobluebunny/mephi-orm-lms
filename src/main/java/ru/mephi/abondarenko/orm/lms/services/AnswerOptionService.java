package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.AnswerOptionUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.AnswerOption;
import ru.mephi.abondarenko.orm.lms.entities.Question;
import ru.mephi.abondarenko.orm.lms.repositories.AnswerOptionRepository;
import ru.mephi.abondarenko.orm.lms.repositories.QuestionRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class AnswerOptionService {
    private final AnswerOptionRepository answerOptionRepository;
    private final QuestionRepository questionRepository;

    public AnswerOption create(AnswerOptionUpsertRequest req) {
        AnswerOption o = new AnswerOption();
        apply(o, req);
        return answerOptionRepository.save(o);
    }

    @Transactional(readOnly = true)
    public AnswerOption get(Long id) {
        return answerOptionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "AnswerOption not found: " + id));
    }

    public AnswerOption update(Long id, AnswerOptionUpsertRequest req) {
        AnswerOption o = get(id);
        apply(o, req);
        return answerOptionRepository.save(o);
    }

    public void delete(Long id) {
        if (!answerOptionRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "AnswerOption not found: " + id);
        }
        answerOptionRepository.deleteById(id);
    }

    private void apply(AnswerOption o, AnswerOptionUpsertRequest req) {
        Question question = questionRepository.findById(req.questionId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Question not found: " + req.questionId()));

        o.setQuestion(question);
        o.setText(req.text());
        o.setCorrect(req.isCorrect());
    }
}
