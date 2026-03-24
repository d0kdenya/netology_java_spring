package ru.netology.netology_java_spring.service;

import org.springframework.stereotype.Service;
import ru.netology.netology_java_spring.exception.InvalidCredentials;
import ru.netology.netology_java_spring.exception.UnauthorizedUser;
import ru.netology.netology_java_spring.model.Authorities;
import ru.netology.netology_java_spring.model.User;
import ru.netology.netology_java_spring.repository.UserRepository;

import java.util.List;

@Service
public class AuthorizationService {

    private final UserRepository userRepository;

    public AuthorizationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<Authorities> getAuthorities(User user) {
        if (user == null || isEmpty(user.getUser()) || isEmpty(user.getPassword())) {
            throw new InvalidCredentials("User name or password is empty");
        }

        List<Authorities> userAuthorities =
                userRepository.getUserAuthorities(user.getUser(), user.getPassword());

        if (isEmpty(userAuthorities)) {
            throw new UnauthorizedUser("Unknown user " + user.getUser());
        }

        return userAuthorities;
    }

    private boolean isEmpty(String str) {
        return str == null || str.isBlank();
    }

    private boolean isEmpty(List<?> list) {
        return list == null || list.isEmpty();
    }
}
