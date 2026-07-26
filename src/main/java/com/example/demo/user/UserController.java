package com.example.demo.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<User> createUser(@RequestBody UserCreateDto userCreateDto) throws UserAlreadyExistsException {
        User user = userService.createUser(userCreateDto);
        return new ResponseEntity<>(user,  HttpStatus.CREATED);
    }

    @GetMapping("/{username}")
    @ResponseStatus(HttpStatus.OK)
    public User getUser(@PathVariable String username) throws UserNotFoundException {
        return userService.getUser(username);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}
