package com.example.demo.controller;

import com.example.demo.model.Footballer;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class FootballerController {

    @GetMapping("/add-player")
    public String showForm(Model model) {
        if (!model.containsAttribute("player")) {
            model.addAttribute("player", new Footballer());
        }
        return "add-player";
    }

    @PostMapping("/save-player")
    public String savePlayer(@ModelAttribute Footballer player, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("savedPlayer", player);
        return "redirect:/player-result";
    }


    @GetMapping("/player-result")
    public String showResult(Model model) {
        if (!model.containsAttribute("savedPlayer")) {
            return "redirect:/add-player";
        }
        return "player-result";
    }
}