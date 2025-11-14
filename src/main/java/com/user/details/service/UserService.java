package com.user.details.service;
import com.user.details.model.User;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    public List<User>getAllUsers(){
        return List.of(
            new User("Ram","ram@gmail.com","7846467384"),
            new User("Vinod","vinod@gamil.com","98883992"),
            new User("Raj","raj@gmail.com","3452627722")
        );
    }
}
