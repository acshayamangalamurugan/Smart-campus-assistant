package com.project.smartcampus.service;

import com.project.smartcampus.model.User;
import com.project.smartcampus.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class UserService {
    private  UserRepo userRepo;
    public UserService(UserRepo userRepo){
        this.userRepo=userRepo;
    }
    public User createUser(User user){
        return userRepo.save(user);
    }
    public List<User> getAllUser(){
        return userRepo.findAll();
    }
    public User getUserById(Long id) {
        return userRepo.findById(id).orElse(null);
    }
    public User updateUser(Long id,User newUser){
        User existingUser=userRepo.findById(id).orElse(null);
        if (existingUser!=null){
            existingUser.setName(newUser.getName());
            existingUser.setEmail(newUser.getEmail());
            return userRepo.save(existingUser);
        }
        return null;
    }
    public void deleteUser(Long id){
        userRepo.deleteById(id);
    }
}
