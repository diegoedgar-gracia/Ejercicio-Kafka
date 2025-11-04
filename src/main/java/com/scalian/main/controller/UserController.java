package com.scalian.main.controller;


import com.scalian.main.domain.entities.User;
import com.scalian.main.domain.mapper.UserMapper;
import com.scalian.main.domain.request.UserRequest;
import com.scalian.main.domain.response.UserResponse;
import com.scalian.main.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

import static com.scalian.main.domain.mapper.UserMapper.toResponse;


@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;
    public UserController(UserService service) { this.service = service; }

    @GetMapping
    public List<UserResponse> getAll() {
        return service.findAll().stream().map(UserMapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable Long id) {
        User u = service.findById(id);
        return toResponse(u);
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest req) {
        User created = service.create(req.name());
        UserResponse body = toResponse(created);
        return ResponseEntity
                .created(URI.create("/api/users/" + body.id()))
                .body(body);
    }
}
