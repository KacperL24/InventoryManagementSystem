package org.kacper.inventorymanagementsystem.Controllers;

import org.kacper.inventorymanagementsystem.CurrentUser;
import org.kacper.inventorymanagementsystem.Entities.Item;
import org.kacper.inventorymanagementsystem.Entities.UserProfile;
import org.kacper.inventorymanagementsystem.Repositories.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class PalletController {
    private final ItemRepository itemRepo;
    private final UserRepository userRepo;
    private CurrentUser currentUser;

    public PalletController(ItemRepository itemRepo, UserRepository userRepo, CurrentUser currentUser) {
        this.itemRepo = itemRepo;
        this.userRepo = userRepo;
        this.currentUser = currentUser;
    }

    @GetMapping("/home/newpallet")
    public String newPallet(Model model) {
        if (currentUser.getUser() == null) {return "redirect:/";}
        List<Item> items = itemRepo.findAll();
        model.addAttribute("items", items);

        return "newpallet";
    }

    @PostMapping("/home/newpallet")
    public String newPallet(@RequestParam long itemId, @RequestParam String location, @RequestParam float weight, Model model) {
        List<Item> items = itemRepo.findAll();
        model.addAttribute("items", items);

        return "redirect:/home/newpallet";
    }

    @GetMapping("/home/pallets")
    public String pallets() {
        if (currentUser.getUser() == null) {return "redirect:/";}

        return "pallets";
    }
}
