package com.example.microservice_client;

import com.example.microservice_client.entities.Client;
import com.example.microservice_client.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@EnableDiscoveryClient
@SpringBootApplication
public class MicroserviceClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(MicroserviceClientApplication.class, args);
    }

    @Bean
    CommandLineRunner initialiserBaseH2(ClientRepository clientRepository) {
        return args -> {
            clientRepository.save(new Client( "Rabab SELIMANI", 23f));
            clientRepository.save(new Client( "Amal RAMI", 22f));
            clientRepository.save(new Client( "Samir SAFI", 22f));
        };


    }
}
