package com.example.coderhack.service;

import com.example.coderhack.entity.User;
import com.example.coderhack.repository.UserRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAllByOrderByScoreDesc();
    }

    public Optional<User> getUserById(String userId) {
        return userRepository.findById(userId);
    }

    public User registerUser(User user) {
        if (user.getUserId() == null || user.getUsername() == null) {
            throw new IllegalArgumentException("User ID and Username are required.");
        }
        if (userRepository.existsById(user.getUserId())) {
            throw new IllegalStateException("User with this ID already exists.");
        }
        user.setScore(0);
        user.setBadges(new HashSet<>());
        return userRepository.save(user);
    }

    public Optional<User> updateScore(String userId, int newScore) {
        if (newScore < 0 || newScore > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100.");
        }
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setScore(newScore);
            user.updateBadges();
            return Optional.of(userRepository.save(user));
        }
        return Optional.empty();
    }

    public boolean deleteUser(String userId) {
        if (userRepository.existsById(userId)) {
            userRepository.deleteById(userId);
            return true;
        }
        return false;
    }
}