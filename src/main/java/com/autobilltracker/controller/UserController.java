package com.autobilltracker.controller;

import com.autobilltracker.entities.User;
import com.autobilltracker.records.*;

import com.autobilltracker.services.UserService;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;


@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(@Lazy UserService userService) {
        this.userService = userService;
    }
    /********************************************************************************************************************/
    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody CreateUserRequest createUserRequest){
     return ResponseEntity.ok(new ResponseRecord<>(
             201,
             "User created",
             userService.createUser(createUserRequest),
             null,
             LocalDateTime.now()
     ));
    }

   /*********************************************************************************************************************/
    @PostMapping("/{userId}")
    public ResponseEntity<?> getAllUsers(@PathVariable("userId") Long userId,@RequestBody SearchRequest payloadRecord) {
        Page<User> users= userService.getAllUsers(userId,payloadRecord);
       return ResponseEntity.ok( new ResponseRecord<>(
                200,
                    "Data retrived successfully",
                users.getContent(),
                new Meta(
                        users.getNumber(),
                        users.getSize(),
                        users.getTotalElements(),
                        users.getTotalPages()
                ),
                LocalDateTime.now()
        ));
    }

    /*********************************************************************************************************************/
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable("id") Long id) {
        return ResponseEntity.ok( new ResponseRecord<>(
                200,
                "Data retrived successfully",
                userService.getByUserId(id),
                null,
                LocalDateTime.now()
        ));
    }
    /*********************************************************************************************************************/
    @PatchMapping
    public ResponseEntity<?> updateUser(@RequestBody UpdateUserRequest userDetails) {
        return ResponseEntity.ok(new ResponseRecord<>(
                201,
                "User updated successfully...",
                userService.updateUser(userDetails),
                null,
                LocalDateTime.now()
        ));
    }
    /*********************************************************************************************************************/
    @PatchMapping("/{id}/password")
    public ResponseEntity<?> updateUserPassword(@PathVariable("id") Long id,@RequestBody UpdatePasswordRequest request){
        return ResponseEntity.ok(new ResponseRecord<>(
                201,
                "User created",
                userService.updateUserPassword(id,request),
                null,
                LocalDateTime.now()
        ));
    }

    /*********************************************************************************************************************/
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable("id")Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok( new ResponseRecord<>(
                200,
                "User deleted successfully",
               null,
                null,
                LocalDateTime.now()
        ));
    }
}
