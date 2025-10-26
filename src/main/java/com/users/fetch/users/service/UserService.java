package com.users.fetch.users.service;

import com.users.fetch.users.entity.User;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    private final Map<Long, User> users = new HashMap<>();

    public UserService() {
        users.put(1L, new User(1L, "Robert", "robert@solutions.architecht"));
        users.put(2L, new User(2L, "Masisi", "masisi@solutions.architecht"));
        users.put(3L, new User(3L, "Njiiru", "njiiru@solutions.architecht"));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }


}
