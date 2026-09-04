package org.kacper.inventorymanagementsystem.Controllers;

import org.kacper.inventorymanagementsystem.CurrentUser;
import org.kacper.inventorymanagementsystem.Repositories.LogRepository;
import org.kacper.inventorymanagementsystem.Repositories.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LogController {
    private final UserRepository userRepo;
    private final LogRepository logRepo;
    private final CurrentUser currentUser;

    public LogController(UserRepository userRepo, LogRepository logRepo, CurrentUser currentUser) {
        this.userRepo = userRepo;
        this.logRepo = logRepo;
        this.currentUser = currentUser;
    }

    @GetMapping("/home/logs")
    public String logs(Model model) {
        if (currentUser.getUser() == null) {return "redirect:/";}
        model.addAttribute("logs", logRepo.findAll());

        return "logs";
    }
}
