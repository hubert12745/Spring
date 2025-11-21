package com.example.spring.service;

import java.util.List;
import java.util.ArrayList;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import com.example.spring.model.Person;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.web.context.WebApplicationContext;

@Service
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class PersonService {

    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int index) {
        if (index < 0 || index >= people.size()) {
            return null;
        }
        return people.get(index);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public void setPerson(int index, Person person) {
        if (index >= 0 && index < people.size()) {
            people.set(index, person);
        }
    }

    public void removePerson(int index) {
        if (index >= 0 && index < people.size()) {
            people.remove(index);
        }
    }
}