package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.TagUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Tag;
import ru.mephi.abondarenko.orm.lms.services.TagService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tags")
public class TagController {
    private final TagService tagService;

    @PostMapping
    public Tag create(@RequestBody @Valid TagUpsertRequest req) {
        return tagService.create(req);
    }

    @GetMapping("/{id}")
    public Tag get(@PathVariable Long id) {
        return tagService.get(id);
    }

    @PutMapping("/{id}")
    public Tag update(@PathVariable Long id, @RequestBody @Valid TagUpsertRequest req) {
        return tagService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        tagService.delete(id);
    }
}
