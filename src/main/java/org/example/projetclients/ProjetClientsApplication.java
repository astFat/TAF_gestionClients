package org.example.projetclients;

import org.example.projetclients.entities.Client;
import org.example.projetclients.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProjetClientsApplication {

    public static void main(String[] args) {SpringApplication.run(ProjetClientsApplication.class, args);}
    @Bean
    CommandLineRunner start(ClientRepository clientRepository) {
        return args -> {
            clientRepository.save(Client.builder()
                    .nom("ALAMI")
                    .age(35)
                    .build());
            clientRepository.save(Client.builder()
                    .nom("BENNANI")
                    .age(30)
                    .build());
            clientRepository.findAll().forEach(System.out::println);





        };
    }
}
