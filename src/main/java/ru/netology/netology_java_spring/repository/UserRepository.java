package ru.netology.netology_java_spring.repository;

import org.springframework.stereotype.Repository;
import ru.netology.netology_java_spring.model.Authorities;

import java.util.List;
import java.util.Map;

@Repository
public class UserRepository {

    private final Map<String, UserData> users = Map.of(
            "admin", new UserData("admin", List.of(Authorities.READ, Authorities.WRITE, Authorities.DELETE)),
            "user", new UserData("1234", List.of(Authorities.READ)),
            "writer", new UserData("write", List.of(Authorities.READ, Authorities.WRITE))
    );

    public List<Authorities> getUserAuthorities(String user, String password) {
        UserData userData = users.get(user);

        if (userData == null) {
            return List.of();
        }

        if (!userData.password().equals(password)) {
            return List.of();
        }

        return userData.authorities();
    }

    private record UserData(String password, List<Authorities> authorities) {
    }
}
