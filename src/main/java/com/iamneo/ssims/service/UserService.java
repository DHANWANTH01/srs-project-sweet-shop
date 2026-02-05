package com.iamneo.ssims.service;

import com.iamneo.ssims.model.User;
import com.iamneo.ssims.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public Optional<User> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(user -> user.getPassword().equals(password));
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }
}
