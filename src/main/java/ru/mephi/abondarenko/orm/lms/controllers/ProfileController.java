package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.ProfileUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Profile;
import ru.mephi.abondarenko.orm.lms.services.ProfileService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/profiles")
public class ProfileController {
    private final ProfileService profileService;

    @PostMapping
    public Profile create(@RequestBody @Valid ProfileUpsertRequest req) {
        return profileService.create(req);
    }

    @GetMapping("/{id}")
    public Profile get(@PathVariable Long id) {
        return profileService.get(id);
    }

    @PutMapping("/{id}")
    public Profile update(@PathVariable Long id, @RequestBody @Valid ProfileUpsertRequest req) {
        return profileService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        profileService.delete(id);
    }
}
