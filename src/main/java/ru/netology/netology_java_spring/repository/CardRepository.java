package ru.netology.netology_java_spring.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import ru.netology.netology_java_spring.model.Card;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class CardRepository {

    private final Map<String, Card> cards = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        cards.put("1111222233334444", new Card("1111222233334444", "12/30", "123", 100_000));
        cards.put("5555666677778888", new Card("5555666677778888", "11/29", "456", 50_000));
    }

    public Optional<Card> findByNumber(String number) {
        return Optional.ofNullable(cards.get(number));
    }
}