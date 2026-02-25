package com.autobilltracker.services.serviceImpl;

import com.autobilltracker.specification.builder.SpecificationBuilder;
import com.autobilltracker.entities.User;
import com.autobilltracker.exceptions.custom.BadRequestException;
import com.autobilltracker.exceptions.custom.ResouceNotFoundException;
import com.autobilltracker.records.CreateUserRequest;
import com.autobilltracker.records.SearchRequest;

import com.autobilltracker.records.UpdatePasswordRequest;
import com.autobilltracker.records.UpdateUserRequest;
import com.autobilltracker.services.UserService;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.autobilltracker.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Lazy
@Service
public  class UserServiceImpl implements UserService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final SpecificationBuilder specBuilder;
    public UserServiceImpl(@Lazy PasswordEncoder passwordEncoder,
                            @Lazy UserRepository userRepository,
                            @Lazy SpecificationBuilder specBuilder) {
        this.passwordEncoder=passwordEncoder;
        this.userRepository = userRepository;
        this.specBuilder=specBuilder;
    }

    /*********************************************************************************************************************/
    @Override
    public User createUser(CreateUserRequest createUserRequest) {
        if(createUserRequest==null){ throw new BadRequestException("Payload cannot be null..");}
        if(userRepository.existsByEmail(createUserRequest.email())){ throw new BadRequestException("Email already exists");}
        return userRepository.save(new User(createUserRequest.email(),createUserRequest.username(),passwordEncoder.encode(createUserRequest.passowrd()),createUserRequest.timezone()));
    }

    /*********************************************************************************************************************/
    @Override
    public Page<User> getAllUsers(Long userId,SearchRequest payloadRecord) {
        User user= userRepository.findById(userId).orElseThrow(()-> new ResouceNotFoundException("User not found with id:"+userId));
        Specification<User> specification= specBuilder.build(payloadRecord.filterList(),user.getRole(),userId);
        Pageable pageable=PageRequest.of(payloadRecord.currentPage(),payloadRecord.size(), Sort.by(payloadRecord.direction(),payloadRecord.sortBy()));
       return userRepository.findAll(specification, pageable);
    }

    /***********************************************************************************************************************/
    @Override
    public Optional<User> getByUserId(Long id) {
        if(id<=0){
            throw new IllegalArgumentException("Id cannot be negative....");
        }
        return Optional.ofNullable(userRepository.findById(id).orElseThrow(() -> new ResouceNotFoundException("Resource Not Found: "+id)));
    }

    /***********************************************************************************************************************/
    @Override
    @Transactional
    public User updateUser(UpdateUserRequest userDetails) {
        if(userDetails == null){throw new BadRequestException("Request cannot be empty...");}
       User existingUser= userRepository.findById(userDetails.id())
                .orElseThrow(() -> new ResouceNotFoundException("No such resource exists for id: " + userDetails.id()));
        existingUser.setUsername(userDetails.username());
        existingUser.setTimezone(userDetails.timezone());
        return existingUser;
    }

    /***********************************************************************************************************************/
    @Override
    public void deleteUser(Long id) {
        if (id <= 0) {throw new IllegalArgumentException("Id must be positive");}
        if (!userRepository.existsById(id)) {throw new ResouceNotFoundException("User not found with id: " + id);}
        userRepository.deleteById(id);
    }

    /***********************************************************************************************************************/
    @Override
    @Transactional
    public User updateUserPassword(Long id,UpdatePasswordRequest request) {
        if(request==null){throw new BadRequestException("Request cannot be empty...");}
        User existingUser = userRepository.findById(id)
                .orElseThrow(()-> new ResouceNotFoundException("No such resource exists for id: "+id));
        if(!passwordEncoder.matches(request.currentPassword(),existingUser.getPassword())){
            throw new BadRequestException("Current password is incorrect. Please try again...");
        }
        if(!request.newPassword().equals(request.confirmPassword())){
            throw new BadRequestException("Passwords do not match");
        }
        existingUser.setPassword(passwordEncoder.encode(request.newPassword()));
        return existingUser;
    }
}