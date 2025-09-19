package com.codegym.springheathdeclaration.controller;

import com.codegym.springheathdeclaration.model.HealthDeclaration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HealthDeclarationController {

    @GetMapping("/heath/form")
    public String showForm(Model model) {
        HealthDeclaration savedForm = new HealthDeclaration();
        if(savedForm == null)
        {
            savedForm = new HealthDeclaration();
        }
        model.addAttribute("form", savedForm);
        return "index";
    }
    @PostMapping("/heath/form")
    public String submitForm(@Validated @ModelAttribute("form") HealthDeclaration form, BindingResult result, Model model) {
        HealthDeclaration savedForm = new HealthDeclaration();
        if(result.hasErrors()) {
            return "index";
        }
        savedForm = form;
        model.addAttribute("form", savedForm);
        return "result";
    }
    @GetMapping("/heath/view")
    public String viewForm(Model model) {
        HealthDeclaration savedForm = new HealthDeclaration();
        model.addAttribute("form", savedForm);
        return "result";
    }


}
