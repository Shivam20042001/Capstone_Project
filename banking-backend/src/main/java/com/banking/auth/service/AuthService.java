package com.banking.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.auth.entity.User;
import com.banking.auth.repository.UserRepository;
import com.banking.common.exception.InvalidRequestException;
import com.banking.common.exception.ResourceNotFoundException;
import com.banking.notification.service.NotificationService;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NotificationService notificationService;

    // 🔑 THIS IS THE LOGIN METHOD
    public String login(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Invalid username"));

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new InvalidRequestException("User account is inactive");
        }

        if (!user.getPassword().equals(password)) {
            throw new InvalidRequestException("Invalid password");
        }

        // create notification on successful login
        notificationService.createNotification(
                user.getId(),
                "Login successful"
        );

        return "Login successful";
    }
}
