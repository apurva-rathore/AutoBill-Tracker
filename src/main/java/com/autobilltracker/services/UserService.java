package com.autobilltracker.services;

import com.autobilltracker.entities.User;

import com.autobilltracker.records.CreateUserRequest;
import com.autobilltracker.records.SearchRequest;
import com.autobilltracker.records.UpdatePasswordRequest;
import com.autobilltracker.records.UpdateUserRequest;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Lazy
@Service
public interface UserService{
    public User createUser(CreateUserRequest createUserRequest);
    public Page<User> getAllUsers(Long userId,SearchRequest payloadRecord);
    public Optional<User> getByUserId(Long id);
    public User updateUser(UpdateUserRequest userDetails);
    public void deleteUser(Long id);
    public User updateUserPassword(Long id,UpdatePasswordRequest request);
}