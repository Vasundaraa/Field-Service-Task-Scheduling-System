package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;

@Service
public interface UserService 
{
    User createUser(User u);
    List<User> getAllUser();
    User getUserByID(Long id);
    User updateUser(Long id,User u);
    Page<User> getPageUsers(int page, int size);
    List<User> getUsersByRole(String role);
}
