package com.JobApp.JobApp.service;


import com.JobApp.JobApp.model.User;
import com.JobApp.JobApp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    public User userSave(User user){

        return repo.save(user);
    }
}
