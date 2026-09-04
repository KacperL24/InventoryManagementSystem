package org.kacper.inventorymanagementsystem.Controllers;

import org.kacper.inventorymanagementsystem.CurrentUser;
import org.kacper.inventorymanagementsystem.Entities.Item;
import org.kacper.inventorymanagementsystem.Entities.UserProfile;
import org.kacper.inventorymanagementsystem.Repositories.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller("/")
public class LoginController {
    private final UserRepository userRepo;
    private CurrentUser currentUser;

    public LoginController(UserRepository userRepo, CurrentUser currentUser) {
        this.userRepo = userRepo;
        this.currentUser = currentUser;

        /* DISABLE LOGIN FOR TESTING */
        userRepo.save(new UserProfile("Kacper", "password"));
        currentUser.setUser(userRepo.findByUsername("Kacper").get());
    }

    @GetMapping()
    public String index() {
        if (currentUser.getUser() != null) {return "redirect:/home";}
        return "index";
    }

    @PostMapping()
    public String login(@RequestParam String username, @RequestParam String password, Model model) {
        model.addAttribute("error", "Error: Username or password is incorrect.");
        if (userRepo.findByUsername(username).isEmpty()) {
            return "index";
        }
        if (!password.equals(userRepo.findByUsername(username).get().getPassword())) {
            return "index";
        }

        currentUser.setUser(userRepo.findByUsername(username).get());
        return "redirect:/home";
    }
}