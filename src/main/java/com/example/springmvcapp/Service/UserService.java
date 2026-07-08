package com.example.springmvcapp.Service;

import com.example.springmvcapp.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    final EncryptionService encryptionService;

    private static final List<User> USERS = new ArrayList<>();

    @Autowired
    public UserService(EncryptionService encryptionService) {
        this.encryptionService = encryptionService;
    }

    public String login(String email, String password) {
        try {
            String encryptedPassword = encryptionService.encrypt(password);
            final User user = USERS.stream().filter(e -> e.getEmail().equalsIgnoreCase(email) && e.getPassword().equals(encryptedPassword)).findFirst().orElse(null);

            return "Login " + (user != null ? "successful" : "unsuccessful");
        } catch (Exception e) {
            return "Login unsuccessful";
        }
    }

    public String register(String email, String password) {
        try {
            String encryptedPassword = encryptionService.encrypt(password);
            final User user = USERS.stream().filter(e -> e.getEmail().equalsIgnoreCase(email)).findFirst().orElse(null);

            if (user != null) {
                return "Registration unsuccessful";
            } else {
                final long newId = USERS.size();
                USERS.add(new User(newId, email, encryptedPassword));
            }
        } catch (Exception e) {
            return "Registration unsuccessful";
        }
    }
}
