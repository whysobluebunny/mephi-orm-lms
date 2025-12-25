package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.ProfileUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Profile;
import ru.mephi.abondarenko.orm.lms.entities.User;
import ru.mephi.abondarenko.orm.lms.repositories.ProfileRepository;
import ru.mephi.abondarenko.orm.lms.repositories.UserRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class ProfileService {
    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    public Profile create(ProfileUpsertRequest req) {
        Profile p = new Profile();
        apply(p, req);
        p.setId(null);
        return profileRepository.save(p);
    }

    @Transactional(readOnly = true)
    public Profile get(Long id) {
        return profileRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Profile not found: " + id));
    }

    public Profile update(Long id, ProfileUpsertRequest req) {
        Profile p = get(id);
        apply(p, req);
        return profileRepository.save(p);
    }

    public void delete(Long id) {
        if (!profileRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Profile not found: " + id);
        }
        profileRepository.deleteById(id);
    }

    private void apply(Profile p, ProfileUpsertRequest req) {
        User user = userRepository.findById(req.userId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "User not found: " + req.userId()));

        p.setUser(user);
        p.setBio(req.bio());
        p.setAvatarUrl(req.avatarUrl());
    }
}
