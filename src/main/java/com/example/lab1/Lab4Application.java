package com.example.lab1;

import com.example.lab1.model.*;
import com.example.lab1.repository.PCRepository;
import com.example.lab1.service.PCService; // Імпорт сервісу
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Optional;

@SpringBootApplication
public class Lab4Application {

    public static void main(String[] args) {
        SpringApplication.run(Lab4Application.class, args);
    }

    @Bean
    public CommandLineRunner demo(PCRepository pcRepository, PCService pcService) {
        return (args) -> {
            System.out.println("=== 1. CREATE ===");

            PC myPc = new PC();
            myPc.setName("Gaming Beast");
            myPc.setMonitor(new Monitor(27));
            myPc.addGame(new Game("Cyberpunk 2077"));
            myPc.addGame(new Game("Minecraft"));
            myPc.addProgrammer(new Programmer("Ivan"));

            pcRepository.save(myPc);
            Long id = myPc.getId();
            System.out.println("Saved PC with ID: " + id);


            System.out.println("\n=== 2. READ (LAZY Loading Test) ===");

            pcService.printPcWithDetails(id);


            System.out.println("\n=== 3. UPDATE ===");
            Optional<PC> pcOpt = pcRepository.findById(id);
            if (pcOpt.isPresent()) {
                PC pcToUpdate = pcOpt.get();
                pcToUpdate.setName("Updated Workstation");
                pcRepository.save(pcToUpdate);
                System.out.println("Updated Name: " + pcToUpdate.getName());
            }
        };
    }
}