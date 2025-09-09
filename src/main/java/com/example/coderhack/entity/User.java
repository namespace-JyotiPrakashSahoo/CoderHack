package com.example.coderhack.entity;

import lombok.Data;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.HashSet;
import java.util.Comparator;
import java.util.stream.Collectors;

// --- Entity Layer ---
@Document(collection = "users")
@Data
public class User {
    @Id
    private String userId;
    private String username;
    private int score = 0;
    private Set<String> badges = new HashSet<>();

    // Constructors
    public User() {
    }

    public User(String userId, String username) {
        this.userId = userId;
        this.username = username;
    }

    // Logic to update badges based on score
    public void updateBadges() {
        if (this.score >= 60) {
            this.badges.add("Code Ninja");
            this.badges.add("Code Champ");
            this.badges.add("Code Master");
        } else if (this.score >= 30) {
            this.badges.add("Code Ninja");
            this.badges.add("Code Champ");
        } else if (this.score >= 1) {
            this.badges.add("Code Ninja");
        }
    }
}