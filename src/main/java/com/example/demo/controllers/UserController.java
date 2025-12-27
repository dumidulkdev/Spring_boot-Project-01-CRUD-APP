package com.example.demo.controllers;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.models.User;
import com.example.demo.repositories.UserRepo;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserRepo userRepo;

    public UserController(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    //Get all the users
    @GetMapping
    public List<User> getUsers() {
        return userRepo.findAll();
    }

    //Get a specific user when provide the id
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id){
        return userRepo.findById(id).orElseThrow(() ->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found with this id "+ id));
    }

    //Create new user
    @PostMapping
    public User createUser(@RequestBody User user) {        
        return userRepo.save(user);
    }

    //Delete a user from database
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        if (!userRepo.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        userRepo.deleteById(id);

        return ResponseEntity.status(HttpStatus.OK).body("user deleted");
    }

    //Edit a user in database
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUSer(@PathVariable Long id, @RequestBody User UpdatedUser) {
        User user = userRepo.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));

        user.setName(UpdatedUser.getName());
        user.setEmail(UpdatedUser.getEmail());

        User savedUser = userRepo.save(user);
        return ResponseEntity.ok(savedUser);
    }




    



    
}
