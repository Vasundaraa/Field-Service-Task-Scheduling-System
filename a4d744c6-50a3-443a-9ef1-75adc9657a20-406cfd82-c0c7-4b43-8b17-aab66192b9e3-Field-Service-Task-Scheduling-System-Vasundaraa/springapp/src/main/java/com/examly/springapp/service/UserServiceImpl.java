package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService
{
    private final UserRepository uRepo;

    
    public UserServiceImpl(UserRepository uRepo) {
        this.uRepo = uRepo;
    }
    public User createUser(User u)
    {
        return uRepo.save(u);
    }
    public List<User> getAllUser()
    {
        List<User>u=uRepo.findAll();
        if(u.isEmpty())
        {
            throw new RuntimeException("Not found");
        }
        else
        {
            return u;
        }
    }
    public User getUserByID(Long id)
    {
        return uRepo.findById(id).orElseThrow(()-> new RuntimeException("Not found"));
    }
    public User updateUser(Long id,User u)
  {
    User exiuser=uRepo.findById(id).orElseThrow(()->new RuntimeException("not found"));

    exiuser.setName(u.getName());
    exiuser.setEmail(u.getEmail());
    exiuser.setRole(u.getRole());
    return uRepo.save(exiuser);
  }
  public Page<User> getPageUsers(int page, int size)
  {
    return uRepo.findAll(PageRequest.of(page, size));
  }
  public List<User> getUsersByRole(String role) {
        return uRepo.findByRole(role);
    }
}
