package com.example.booktracker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
public class BuchController {

    @Autowired
    private BuchService service;

    @GetMapping("/")
    public Iterable<Buch> getBuecher(){
        return service.getAll();
    }

    @PostMapping("/")
    public Buch createBuch(@RequestBody Buch buch){
        return service.save(buch);
    }
}
