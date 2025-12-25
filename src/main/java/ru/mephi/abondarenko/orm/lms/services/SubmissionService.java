package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.SubmissionUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Assignment;
import ru.mephi.abondarenko.orm.lms.entities.Submission;
import ru.mephi.abondarenko.orm.lms.entities.User;
import ru.mephi.abondarenko.orm.lms.repositories.AssignmentRepository;
import ru.mephi.abondarenko.orm.lms.repositories.SubmissionRepository;
import ru.mephi.abondarenko.orm.lms.repositories.UserRepository;

import java.time.Instant;
import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class SubmissionService {
    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<Submission> listAll() {
        return submissionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Submission> listByAssignmentId(Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }

    @Transactional(readOnly = true)
    public List<Submission> listByStudentId(Long studentId) {
        return submissionRepository.findByStudentId(studentId);
    }


    public Submission create(SubmissionUpsertRequest req) {
        Submission s = new Submission();
        apply(s, req, true);
        return submissionRepository.save(s);
    }

    @Transactional(readOnly = true)
    public Submission get(Long id) {
        return submissionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Submission not found: " + id));
    }

    public Submission update(Long id, SubmissionUpsertRequest req) {
        Submission s = get(id);
        apply(s, req, false);
        return submissionRepository.save(s);
    }

    public void delete(Long id) {
        if (!submissionRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Submission not found: " + id);
        }
        submissionRepository.deleteById(id);
    }

    private void apply(Submission s, SubmissionUpsertRequest req, boolean isCreate) {
        Assignment assignment = assignmentRepository.findById(req.assignmentId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Assignment not found: " + req.assignmentId()));
        User student = userRepository.findById(req.studentId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "User(student) not found: " + req.studentId()));

        s.setAssignment(assignment);
        s.setStudent(student);

        if (req.submittedAt() != null) {
            s.setSubmittedAt(req.submittedAt());
        } else if (isCreate && s.getSubmittedAt() == null) {
            s.setSubmittedAt(Instant.now());
        }

        s.setContent(req.content());
        s.setScore(req.score());
        s.setFeedback(req.feedback());
    }
}
