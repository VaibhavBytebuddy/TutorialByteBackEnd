package com.example.demo.controller;

import com.example.demo.dto.LoginDto;
import com.example.demo.dto.SignUpDto;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:4200")
public class UserController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<?> createUser(@Valid @RequestBody SignUpDto user)
    {
        return userService.createUser(user);
    }

   


    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody LoginDto user)
    {
        return userService.loginUser(user);
    }
    @GetMapping
    public ResponseEntity<List<User>> getAllUser()
    {
        return userService.getAllUser();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<User> update(@PathVariable String id,@Valid @RequestBody User user)
    {
        return userService.updateUser(id,user);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<User> delete(@PathVariable String id)
    {
        return userService.deleteUser(id);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable String id)
    {
        return userService.getById(id);
    }


}
