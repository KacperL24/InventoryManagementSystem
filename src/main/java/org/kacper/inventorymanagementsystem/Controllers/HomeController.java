package org.kacper.inventorymanagementsystem.Controllers;

import org.kacper.inventorymanagementsystem.CurrentUser;
import org.kacper.inventorymanagementsystem.Repositories.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {
    private final UserRepository userRepo;
    private final CurrentUser currentUser;

    public HomeController(UserRepository userRepo, CurrentUser currentUser) {
        this.userRepo = userRepo;
        this.currentUser = currentUser;
    }

    @GetMapping("/home")
    public String home() {
        if (currentUser.getUser() == null) {return "redirect:/";}
        return "home";
    }
}
