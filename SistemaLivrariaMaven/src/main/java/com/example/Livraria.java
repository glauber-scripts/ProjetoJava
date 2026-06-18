package com.example;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootConfiguration
@EnableAutoConfiguration
@ComponentScan
public class Livraria {
    public static void main(String[] args) {
        //InserirLivro.inserir();
        //ListarLivros.listar();
        SpringApplication.run(Livraria.class, args);
    }
}