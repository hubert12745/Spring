package com.example.spring.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.spring.model.Person;
import com.example.spring.service.PersonService;
import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/api/people")
public class PersonRestController {

    private final PersonService personService;

    public PersonRestController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping
    public List<Person> getPeople() {
        return personService.getPeople();
    }

    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index) {
        Person person = personService.getPerson(index);
        if (person == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(person);
    }

    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        personService.addPerson(person);
        int newIndex = personService.getPeople().size() - 1;
        return ResponseEntity
                .created(URI.create("/api/people/" + newIndex))
                .body(person);
    }

    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index, @RequestBody Person updated) {
        Person existing = personService.getPerson(index);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        personService.setPerson(index, updated);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deletePerson(@PathVariable int index) {
        Person existing = personService.getPerson(index);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        personService.removePerson(index);
        return ResponseEntity.noContent().build();
    }
}