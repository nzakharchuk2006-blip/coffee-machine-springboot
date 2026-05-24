package org.example.coffeemachine.controller;

import org.example.coffeemachine.model.Purchase;
import org.example.coffeemachine.service.DrinkService;
import org.example.coffeemachine.service.PurchaseService;
import org.example.coffeemachine.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/purchase")
public class PurchaseController {

    private final PurchaseService purchaseService;
    private final UserService userService;
    private final DrinkService drinkService;

    public PurchaseController(PurchaseService purchaseService,
                              UserService userService,
                              DrinkService drinkService) {
        this.purchaseService = purchaseService;
        this.userService = userService;
        this.drinkService = drinkService;
    }

    @GetMapping
    public String form(Model model) {
        model.addAttribute("users", userService.findAll());
        model.addAttribute("drinks", drinkService.findAll());
        return "purchase";
    }

    @PostMapping
    public String buy(@RequestParam Long userId,
                      @RequestParam Long drinkId,
                      @RequestParam int quantity,
                      Model model) {
        try {
            Purchase purchase = purchaseService.buyDrink(userId, drinkId, quantity);
            model.addAttribute("message", "Покупку успішно виконано");
            model.addAttribute("purchase", purchase);
        } catch (RuntimeException exception) {
            model.addAttribute("message", exception.getMessage());
            model.addAttribute("purchase", null);
        }

        return "result";
    }
}