package com.example.demo.user;

import io.opentelemetry.instrumentation.annotations.WithSpan;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Slf4j
@Service
@RequestMapping
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @WithSpan
    public User createUser(UserCreateDto userCreateDto) throws UserAlreadyExistsException {
        log.info("Creating user: {}", userCreateDto);
        User user = User.builder().username(userCreateDto.username()).build();

        try {
            return userRepository.save(user);
        } catch (DataIntegrityViolationException e) {
            throw new UserAlreadyExistsException("User \"" + user.getUsername() + "\" already exists");
        }
    }

    @WithSpan
    public User getUser(String username) throws UserNotFoundException {
        log.info("Retrieving user: {}", username);
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User \"" + username + "\" does not exist"));
    }

    @WithSpan
    public List<User> getAllUsers() {
        log.info("Retrieving all users");
        return (List<User>) userRepository.findAll();
    }
}
