package com.example.booktracker;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BuchRepository extends CrudRepository<Buch, Long> {

}
