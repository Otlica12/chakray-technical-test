package com.chakray.Controller;

import com.chakray.DTO.LoginRequest;
import com.chakray.Model.User;
import com.chakray.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<User>> getUsers(@RequestParam(required = false) String sortedBy, @RequestParam(required = false) String filter){
        List<User> users = userService.getUsers(sortedBy, filter);
        users.forEach(u -> u.setPassword(null));

        return ResponseEntity.ok(users);
    }

    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user){
        User save = userService.createUser(user);
        save.setPassword(null);
        return ResponseEntity.ok(save);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable String id, @RequestBody User user){
        User updated = userService.updateUser(id, user);

        updated.setPassword(null);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id){
        userService.deteleUser(id);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest){
        String response = userService.login(loginRequest.getTaxId(), loginRequest.getPassword());

        return ResponseEntity.ok(response);
    }


}
