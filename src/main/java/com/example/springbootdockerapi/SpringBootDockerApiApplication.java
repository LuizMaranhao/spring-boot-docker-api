package com.example.springbootdockerapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController // Adicionado: indica que esta classe terá endpoints REST
public class SpringBootDockerApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootDockerApiApplication.class, args);
    }

    // Adicionado: Este é o seu endpoint GET solicitado no desafio
    @GetMapping("/api/data")
    public String getStaticData() {
        // Retorna um dado estático (String)
        return "Olá! Esta é uma API Spring Boot rodando dentro de um container Docker.";
    }
}
