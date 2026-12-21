package com.example.booktracker;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Buch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titel;
    private String autor;
    private int bewertung;
    private String status;

    public Buch(){}

    public Buch(String titel, String autor, int bewertung){
        this.titel = titel;
        this.autor = autor;
        this.bewertung = bewertung;
    }

    public Long getId() { return id ; }

    public String getTitel(){
        return titel;
    }

    public String getAutor() {
        return autor;
    }

    public int getBewertung(){
        return bewertung;
    }

    public String getStatus() { return status; }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitel(String titel) {
        this.titel = titel;
    }

    public void setAutor(String autor) { this.autor = autor; }

    public void setBewertung(int bewertung) {
        this.bewertung = bewertung;
    }

    public void setStatus(String status) { this.status = status; }
}
