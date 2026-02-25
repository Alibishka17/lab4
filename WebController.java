package com.example.demo.controller;

import com.example.demo.model.UserDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class    WebController {

    @GetMapping("/")
    public String showForm(Model model) {
        if (!model.containsAttribute("user")) {
            model.addAttribute("user", new UserDTO());
        }
        return "index";
    }

    @PostMapping("/submit")
    public String submitForm(@ModelAttribute UserDTO user, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("savedUser", user);
        return "redirect:/result";
    }


    @GetMapping("/result")
    public String showResult(Model model) {
        if (!model.containsAttribute("savedUser")) {
            return "redirect:/";
        }
        return "result";
    }
}