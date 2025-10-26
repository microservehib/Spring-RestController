package com.example.springrestcontroller.repositories;

import com.example.springrestcontroller.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteReposotory extends JpaRepository<Compte, Long> {
}
