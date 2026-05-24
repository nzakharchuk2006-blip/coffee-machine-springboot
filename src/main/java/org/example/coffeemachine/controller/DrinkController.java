package org.example.coffeemachine.controller;

import jakarta.validation.Valid;
import org.example.coffeemachine.model.Drink;
import org.example.coffeemachine.service.DrinkService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/drinks")
public class DrinkController {

    private final DrinkService drinkService;

    public DrinkController(DrinkService drinkService) {
        this.drinkService = drinkService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("drinks", drinkService.findAll());
        return "drinks";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        Drink drink = new Drink();
        drink.setMachineId(1L);
        model.addAttribute("drink", drink);
        return "drink-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("drink", drinkService.findById(id));
        return "drink-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Drink drink,
                       BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "drink-form";
        }

        drinkService.save(drink);
        return "redirect:/drinks";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        drinkService.deleteById(id);
        return "redirect:/drinks";
    }
}