package org.kacper.inventorymanagementsystem.Controllers;

import org.kacper.inventorymanagementsystem.CurrentUser;
import org.kacper.inventorymanagementsystem.Entities.Item;
import org.kacper.inventorymanagementsystem.Entities.UserProfile;
import org.kacper.inventorymanagementsystem.Repositories.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ItemController {
    private final ItemRepository itemRepo;
    private final UserRepository userRepo;
    private CurrentUser currentUser;

    public ItemController(ItemRepository itemRepo, UserRepository userRepo, CurrentUser currentUser) {
        this.itemRepo = itemRepo;
        this.userRepo = userRepo;
        this.currentUser = currentUser;
    }

    @GetMapping("/home/newitem")
    public String newItem() {
        if (currentUser.getUser() == null) {return "redirect:/";}

        return "newitem";
    }

    @PostMapping("/home/newitem")
    public String newItem(@RequestParam Long code, @RequestParam String name, @RequestParam float weight) {
        Item a = new Item(code, name, weight);
        itemRepo.save(a);
        return "redirect:/home/newitem";
    }
}
