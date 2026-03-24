package ru.netology.netology_java_spring.controllers;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.netology_java_spring.annotation.AuthorizedUser;
import ru.netology.netology_java_spring.model.Authorities;
import ru.netology.netology_java_spring.model.User;
import ru.netology.netology_java_spring.service.AuthorizationService;

import java.util.List;


@RestController
public class AuthorizationController {

    private final AuthorizationService service;

    public AuthorizationController(AuthorizationService service) {
        this.service = service;
    }

    @GetMapping("/authorize")
    public List<Authorities> getAuthorities(@AuthorizedUser @Valid User user) {
        return service.getAuthorities(user);
    }
}