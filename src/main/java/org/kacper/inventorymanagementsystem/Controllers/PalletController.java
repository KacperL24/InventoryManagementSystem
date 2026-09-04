package org.kacper.inventorymanagementsystem.Controllers;

import org.kacper.inventorymanagementsystem.CurrentUser;
import org.kacper.inventorymanagementsystem.Entities.Item;
import org.kacper.inventorymanagementsystem.Entities.Log;
import org.kacper.inventorymanagementsystem.Entities.Pallet;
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
    private final PalletRepository palletRepo;
    private final LogRepository logRepo;
    private CurrentUser currentUser;

    public PalletController(ItemRepository itemRepo, UserRepository userRepo, PalletRepository palletRepo, LogRepository logRepo, CurrentUser currentUser) {
        this.itemRepo = itemRepo;
        this.userRepo = userRepo;
        this.palletRepo = palletRepo;
        this.logRepo = logRepo;
        this.currentUser = currentUser;

        itemRepo.save(new Item("Oat Flour", 25));
        itemRepo.save(new Item("Milk", 5));

        palletRepo.save(new Pallet("1001", itemRepo.findByName("Oat Flour").get(), "AF", 50));
        palletRepo.save(new Pallet("1002", itemRepo.findByName("Milk").get(), "B12", 12));
    }

    @GetMapping("/home/newpallet")
    public String newPallet(Model model) {
        if (currentUser.getUser() == null) {return "redirect:/";}
        List<Item> items = itemRepo.findAll();
        model.addAttribute("items", items);

        return "newpallet";
    }

    @PostMapping("/home/newpallet")
    public String newPallet(@RequestParam String id, @RequestParam long itemId, @RequestParam String location, @RequestParam int quantity, Model model) {
        List<Item> items = itemRepo.findAll();
        model.addAttribute("items", items);

        Item chosenItem = itemRepo.findById(itemId).get();
        Pallet newPallet = new Pallet(id, chosenItem, location, quantity);
        palletRepo.save(newPallet);
        logRepo.save(new Log((currentUser.getUser()), newPallet.getId(),"CREATED PALLET " + newPallet.getId().toString()));

        return "redirect:/home/newpallet";
    }

    @GetMapping("/home/pallets")
    public String pallets(Model model) {
        if (currentUser.getUser() == null) {return "redirect:/";}
        model.addAttribute("pallets", palletRepo.findAll());
        return "pallets";
    }

    @GetMapping("/home/pallets/action")
    public String action(@RequestParam String function,
                         @RequestParam String id,
                         @RequestParam(required = false) Integer quantity,
                         @RequestParam(required = false) String location,
                         Model model) {
        if (currentUser.getUser() == null) {return "redirect:/";}
        model.addAttribute("function", function);
        model.addAttribute("pallet", palletRepo.findById(id).get());

        if (function.equals("requestDelete")) {
            return "action";
        } else if (function.equals("requestDetails")) {
            return "action";
        } else if (function.equals("requestQuantity")) {
            return "action";
        } else if (function.equals("requestLocation")) {
            return "action";
        }

        if (function.equals("delete")) {
            logRepo.save(new Log((currentUser.getUser()), palletRepo.findById(id).get().getId(),"DELETE"));
            palletRepo.deleteById(id);
        }
        if (function.equals("setQuantity")) {
            int prevQuantity = quantity;
            Pallet pallet = palletRepo.getById(id);
            pallet.setQuantity(quantity);
            logRepo.save(new Log((currentUser.getUser()), palletRepo.findById(id).get().getId(),"QUANTITY: " + Integer.toString(prevQuantity) + " TO " + Integer.toString(quantity)));
            palletRepo.save(pallet);
        }
        if (function.equals("setLocation")) {
            String prevLocation = location;
            Pallet pallet = palletRepo.getById(id);
            pallet.setLocation(location);
            logRepo.save(new Log((currentUser.getUser()), palletRepo.findById(id).get().getId(),"LOCATION: " + prevLocation + " TO " + location));
            palletRepo.save(pallet);
        }

        return "redirect:/home/pallets";
    }
}
