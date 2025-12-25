package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.QuizSubmissionUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Quiz;
import ru.mephi.abondarenko.orm.lms.entities.QuizSubmission;
import ru.mephi.abondarenko.orm.lms.entities.User;
import ru.mephi.abondarenko.orm.lms.repositories.QuizRepository;
import ru.mephi.abondarenko.orm.lms.repositories.QuizSubmissionRepository;
import ru.mephi.abondarenko.orm.lms.repositories.UserRepository;

import java.time.Instant;
import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class QuizSubmissionService {
    private final QuizSubmissionRepository quizSubmissionRepository;
    private final QuizRepository quizRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<QuizSubmission> listAll() {
        return quizSubmissionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<QuizSubmission> listByQuizId(Long quizId) {
        return quizSubmissionRepository.findByQuizId(quizId);
    }

    @Transactional(readOnly = true)
    public List<QuizSubmission> listByStudentId(Long studentId) {
        return quizSubmissionRepository.findByStudentId(studentId);
    }

    public QuizSubmission create(QuizSubmissionUpsertRequest req) {
        QuizSubmission s = new QuizSubmission();
        apply(s, req, true);
        return quizSubmissionRepository.save(s);
    }

    @Transactional(readOnly = true)
    public QuizSubmission get(Long id) {
        return quizSubmissionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "QuizSubmission not found: " + id));
    }

    public QuizSubmission update(Long id, QuizSubmissionUpsertRequest req) {
        QuizSubmission s = get(id);
        apply(s, req, false);
        return quizSubmissionRepository.save(s);
    }

    public void delete(Long id) {
        if (!quizSubmissionRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "QuizSubmission not found: " + id);
        }
        quizSubmissionRepository.deleteById(id);
    }

    private void apply(QuizSubmission s, QuizSubmissionUpsertRequest req, boolean isCreate) {
        Quiz quiz = quizRepository.findById(req.quizId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Quiz not found: " + req.quizId()));
        User student = userRepository.findById(req.studentId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "User(student) not found: " + req.studentId()));

        s.setQuiz(quiz);
        s.setStudent(student);

        s.setScore(req.score());
        if (req.takenAt() != null) {
            s.setTakenAt(req.takenAt());
        } else if (isCreate && s.getTakenAt() == null) {
            s.setTakenAt(Instant.now());
        }
    }
}
