package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.entities.User;
import ru.mephi.abondarenko.orm.lms.repositories.UserRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final UserRepository userRepository;

    public User create(User user) {
        user.setId(null);
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public User get(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "User not found: " + id));
    }

    public User update(Long id, User patch) {
        User u = get(id);
        u.setName(patch.getName());
        u.setEmail(patch.getEmail());
        u.setRole(patch.getRole());
        return userRepository.save(u);
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "User not found: " + id);
        }
        userRepository.deleteById(id);
    }
}
