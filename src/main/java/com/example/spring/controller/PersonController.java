package com.example.spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.spring.model.Person;
import com.example.spring.service.PersonService;
@Controller
@RequestMapping("/people")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping
    public String listPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people-list";
    }

    @GetMapping("/{index}")
    public String showPerson(@PathVariable int index, Model model) {
        Person person = personService.getPerson(index);
        model.addAttribute("person", person);
        model.addAttribute("index", index);
        return "person-details";
    }
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    @PostMapping("/add")
    public String handleAddForm(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }

}