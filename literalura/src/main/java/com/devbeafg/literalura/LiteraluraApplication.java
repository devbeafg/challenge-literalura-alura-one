package com.devbeafg.literalura;

import com.devbeafg.literalura.console.Biblioteca;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

    private final Biblioteca biblioteca;

    public LiteraluraApplication(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    public static void main(String[] args) {
        SpringApplication.run(LiteraluraApplication.class, args);
    }

    @Override
    public void run(String... args) {
        biblioteca.exibirMenu();
    }
}