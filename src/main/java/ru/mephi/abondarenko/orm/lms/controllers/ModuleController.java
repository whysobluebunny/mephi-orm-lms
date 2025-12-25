package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.ModuleUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Module;
import ru.mephi.abondarenko.orm.lms.services.ModuleService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/modules")
public class ModuleController {
    private final ModuleService moduleService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Module create(@RequestBody @Valid ModuleUpsertRequest req) {
        return moduleService.create(req);
    }

    @GetMapping("/{id}")
    public Module get(@PathVariable Long id) {
        return moduleService.get(id);
    }

    @PutMapping("/{id}")
    public Module update(@PathVariable Long id, @RequestBody @Valid ModuleUpsertRequest req) {
        return moduleService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        moduleService.delete(id);
    }
}
