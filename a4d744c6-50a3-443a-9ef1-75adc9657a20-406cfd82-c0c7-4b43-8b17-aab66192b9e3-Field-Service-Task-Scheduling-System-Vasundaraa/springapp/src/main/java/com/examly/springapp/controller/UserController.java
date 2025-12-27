package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController 
{
    private final UserService uSer;

    public UserController(UserService uSer) {
        this.uSer = uSer;
    }
    @PostMapping
    public ResponseEntity<User> createtask(@RequestBody User user)
    {
        try
        {
            User u=uSer.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(u);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }
    @GetMapping
    public ResponseEntity<List<User>> getAlluser()
    {
        try
        {
            List<User> u=uSer.getAllUser();
            return ResponseEntity.status(HttpStatus.OK).body(u);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id)
    {
        try
        {
            User u = uSer.getUserByID(id);
            return ResponseEntity.status(HttpStatus.OK).body(u);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<User> upduser(@PathVariable Long id,@RequestBody User user)
    {
        try
        {
            User updUser=uSer.updateUser(id, user);
            return ResponseEntity.status(HttpStatus.OK).body(updUser);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<User>> getPageusers(@PathVariable int page, @PathVariable int size)
    {
        try 
        {
            Page<User> users=uSer.getPageUsers(page, size);
            return ResponseEntity.status(HttpStatus.OK).body(users);
        } catch (Exception e) 
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping("/role/{role}")
    public ResponseEntity<List<User>> getUsersByRole(@PathVariable String role) {
        List<User> users = uSer.getUsersByRole(role);
        if (users.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(users);
    }


}
