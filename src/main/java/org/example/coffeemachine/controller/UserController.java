package org.example.coffeemachine.controller;

import jakarta.validation.Valid;
import org.example.coffeemachine.model.Account;
import org.example.coffeemachine.model.User;
import org.example.coffeemachine.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", userService.findAll());
        return "users";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("cardNumber", "");
        model.addAttribute("balance", BigDecimal.valueOf(100));
        return "user-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        User user = userService.findById(id);
        Account account = userService.findAccountByUserId(id).orElse(new Account());

        model.addAttribute("user", user);
        model.addAttribute("cardNumber", account.getCardNumber());
        model.addAttribute("balance", account.getBalance());

        return "user-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute User user,
                       BindingResult bindingResult,
                       @RequestParam String cardNumber,
                       @RequestParam BigDecimal balance,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("cardNumber", cardNumber);
            model.addAttribute("balance", balance);
            return "user-form";
        }

        userService.saveUserWithAccount(user, cardNumber, balance);
        return "redirect:/users";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        userService.deleteById(id);
        return "redirect:/users";
    }
}