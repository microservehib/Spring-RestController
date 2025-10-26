package com.example.springrestcontroller;

import com.example.springrestcontroller.entities.Compte;
import com.example.springrestcontroller.entities.TypeCompte;
import com.example.springrestcontroller.repositories.CompteReposotory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class SpringRestControllerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringRestControllerApplication.class, args);
    }
    @Bean
    CommandLineRunner start(CompteReposotory compteRepository){
        return args -> {
            compteRepository.save(new Compte(null, Math.random()*9000, new Date(), TypeCompte.EPARGNE));
            compteRepository.save(new Compte(null, Math.random()*9000, new Date(), TypeCompte.COURANT));
            compteRepository.save(new Compte(null, Math.random()*9000, new Date(), TypeCompte.EPARGNE));

            compteRepository.findAll().forEach(c -> {
                System.out.println(c.toString());
            });
        };
    }
}
