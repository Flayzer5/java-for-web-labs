package com.example.lab1.service;

import com.example.lab1.model.PC;
import com.example.lab1.repository.PCRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PCService {

    private final PCRepository pcRepository;

    @Transactional
    public void printPcWithDetails(Long id) {
        System.out.println("\n--- Inside Transactional Method ---");

        PC foundPC = pcRepository.findById(id).orElseThrow();

        System.out.println("PC Name: " + foundPC.getName());

        System.out.println("Monitor: " + foundPC.getMonitor().getSize() + " inches");

        System.out.println("Games: " + foundPC.getGames());

        System.out.println("Programmers: " + foundPC.getProgrammers());

        System.out.println("--- End Transactional Method ---\n");
    }
}
