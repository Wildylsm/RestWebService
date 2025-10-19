package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users") // ➜ toutes les routes commenceront par /api/users
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ➤ Récupérer un utilisateur par ID
    @GetMapping("/{id}")
    public User getUser(@PathVariable("id") int id) {
        return userService.getUser(id);
    }

    // ➤ Récupérer tous les utilisateurs
    @GetMapping
    public List<User> getUsers() {
        return userService.getUsers();
    }

    // ➤ Ajouter un nouvel utilisateur
    @PostMapping
    public String addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    // ➤ Mettre à jour un utilisateur existant
    @PutMapping("/{id}")
    public String updateUser(@PathVariable("id") int id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    // ➤ Supprimer un utilisateur
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable("id") int id) {
        userService.deleteUser(id);
        return "User deleted successfully.";
    }
}
