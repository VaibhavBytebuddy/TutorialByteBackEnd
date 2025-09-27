package com.example.demo.service;

import com.example.demo.dto.LoginDto;
import com.example.demo.dto.SignUpDto;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;



    public ResponseEntity<?> createUser( SignUpDto user) {

        log.info("this is createUser method");

        if(userRepository.findByUsername(user.getUsername()).isPresent())
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Username already Present");
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent())
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Gmail already present");
        }

        User user1=new User();
        user1.setUsername(user.getUsername());
        user1.setEmail(user.getEmail());
        user1.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user1);
        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }

    public ResponseEntity<List<User>> getAllUser() {

        List<User> all = userRepository.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(all);
    }

    public ResponseEntity<User> updateUser(String id, @Valid User user) {
        Optional<User> byId = userRepository.findById(id);
        if (byId.isPresent())
        {
            User user1 = byId.get();
            user1.setId(id);
            user1.setUsername(user.getUsername());
            user1.setEmail(user.getEmail());
            user1.setPassword(user.getPassword());

            userRepository.save(user1);
            return ResponseEntity.status(HttpStatus.OK).body(user1);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    public ResponseEntity<User> deleteUser(String id) {
        Optional<User> byId = userRepository.findById(id);
        if (byId.isPresent())
        {
            User user = byId.get();
            userRepository.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body(user);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    public ResponseEntity<User> getById(String id) {
        Optional<User> byId = userRepository.findById(id);
        if(byId.isPresent())
        {
            User user = byId.get();
            return ResponseEntity.status(HttpStatus.OK).body(user);

        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    public ResponseEntity<?> loginUser(@Valid LoginDto user) {
        User userFound = userRepository.findByEmail(user.getEmail()).orElseThrow(() -> new UsernameNotFoundException("User not Found "));

        boolean matches = passwordEncoder.matches(user.getPassword(), userFound.getPassword());
        if (matches)
        {
            return ResponseEntity.status(HttpStatus.OK).body(userFound);
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Password not matched");
        }


    }
}
