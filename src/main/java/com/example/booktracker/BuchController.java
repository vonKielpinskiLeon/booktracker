package com.example.booktracker;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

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

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBuch(@PathVariable Long id){
        boolean geloescht = service.delete(id);
        if(geloescht){
            return ResponseEntity.noContent().build();
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Buch> updateBuch(@PathVariable Long id, @RequestBody Buch buch) {
        Buch aktualisiert = service.update(id, buch);
        if (aktualisiert != null) {
            return ResponseEntity.ok(aktualisiert);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
