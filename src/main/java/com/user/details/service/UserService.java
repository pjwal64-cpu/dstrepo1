package com.user.details.service;

import com.user.details.model.User;
import java.util.List;
import java.util.Arrays;  // Added import for Arrays
import org.springframework.stereotype.Service;

@Service
public class UserService {
    
    // This method returns a hardcoded list of users
    public List<User> getAllUsers() {
        return Arrays.asList(
            new User(1, "Alice", "alice@example.com"),
            new User(2, "Bob", "bob@example.com"),
            new User(3, "Charlie", "charlie@example.com")
        );
    }
}
