package org.example.test005.controller;


import jakarta.validation.Valid;
import org.example.test005.model.Spacecraft;
import org.example.test005.service.SpacecraftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class SpacecraftController {

    @Autowired
    private SpacecraftService service;

    @GetMapping("/")
    public String home(@RequestParam(defaultValue = "0") int page, Model model) {
        Page<Spacecraft> list = service.getAll(page);

        model.addAttribute("list", list);
        model.addAttribute("currentPage", page);
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("spacecraft", new Spacecraft());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Spacecraft s, BindingResult result) {
        if (result.hasErrors()) {
            return "form";
        }
        service.save(s);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("spacecraft", service.findById(id));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
}