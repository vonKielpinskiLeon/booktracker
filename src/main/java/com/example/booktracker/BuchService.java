package com.example.booktracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BuchService {

    @Autowired
    private BuchRepository repo;

    public Buch save(Buch buch){
        return repo.save(buch);
    }

    public Iterable<Buch> getAll(){
        return repo.findAll();
    }

    public boolean delete(Long id){
        if(!repo.existsById(id)){
            return false;
        }
        repo.deleteById(id);
        return true;
    }

    public Buch update(Long id, Buch neuesBuch) {
        return repo.findById(id).map(buch -> {
            buch.setTitel(neuesBuch.getTitel());
            buch.setAutor(neuesBuch.getAutor());
            buch.setBewertung(neuesBuch.getBewertung());
            buch.setStatus(neuesBuch.getStatus());
            return repo.save(buch);
        }).orElse(null);
    }
}
