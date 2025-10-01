package com.example.helloworld;

import com.example.helloworld.print.Print;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class ConsoleHelloWorldApplication {
    public static void main(String[] args) {
        SpringApplication.run(ConsoleHelloWorldApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(
            List<Print> printers
    ) {
        return (String... args) -> {
            printers.getFirst().print();
            System.out.println("Hello from Spring Boot!");
            printers.getLast().print();

        };
    }
}
