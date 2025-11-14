package com.scalian.main.service;


import com.scalian.main.domain.entities.User;
import com.scalian.main.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;

@Service
public class UserService {

    private static final Pattern DNI_PATTERN = Pattern.compile("^[0-9]{8}[A-Z]$");

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> findAll() {
        return repository.findAll();
    }

    public User findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User not found with id " + id));
    }

    public User create(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        return repository.save(new User(null, name));
    }

    public User findByDni(String dni) {
        if (dni == null || dni.isBlank()) {
            throw new IllegalArgumentException("DNI cannot be empty");
        }

        String normalized = dni.trim().toUpperCase();
        if (!DNI_PATTERN.matcher(normalized).matches()) {
            throw new IllegalArgumentException("Formato de DNI inválido: " + dni);
        }

        return repository.findByDni(normalized);
    }
}
