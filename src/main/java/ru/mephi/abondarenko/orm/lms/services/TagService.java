package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.TagUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Tag;
import ru.mephi.abondarenko.orm.lms.repositories.TagRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class TagService {
    private final TagRepository tagRepository;

    public Tag create(TagUpsertRequest req) {
        Tag t = new Tag();
        t.setId(null);
        t.setName(req.name());
        return tagRepository.save(t);
    }

    @Transactional(readOnly = true)
    public Tag get(Long id) {
        return tagRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Tag not found: " + id));
    }

    public Tag update(Long id, TagUpsertRequest req) {
        Tag t = get(id);
        t.setName(req.name());
        return tagRepository.save(t);
    }

    public void delete(Long id) {
        if (!tagRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Tag not found: " + id);
        }
        tagRepository.deleteById(id);
    }
}
