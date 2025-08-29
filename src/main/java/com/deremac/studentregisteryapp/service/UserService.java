package com.deremac.studentregisteryapp.service;

import com.deremac.studentregisteryapp.entity.User;
import com.deremac.studentregisteryapp.repo.UserRepository;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class UserService{

    private final UserRepository userRepository;



    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;

    }

    public User findByEmail(String email) {
        Optional<User> user =  userRepository.findByEmail(email);

        return user.orElse(null);
    }

    public void save(User user) {
        userRepository.save(user);
    }


    public Boolean checkUser(String username, String password) {
        List<User> userList = userRepository.findAll();
        HashMap<String, String> userSet = new HashMap<>();
        for (User user : userList) {
            userSet.put(user.getUsername(), user.getPassword());
        }
        return userSet.containsKey(username) && userSet.get(username).equals(password);
         }
}
