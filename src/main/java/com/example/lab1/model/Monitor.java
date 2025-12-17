package com.example.lab1.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@ToString(exclude = "pc")
public class Monitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int size;

    @OneToOne(mappedBy = "monitor")
    private PC pc;

    public Monitor(int size) {
        this.size = size;
    }
}
