package com.example.lab1.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@ToString(exclude = {"games", "programmers"})
public class PC {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "monitor_id", referencedColumnName = "id")
    private Monitor monitor;

    @OneToMany(mappedBy = "pc", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Game> games = new ArrayList<>();

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinTable(
            name = "pc_programmer",
            joinColumns = @JoinColumn(name = "pc_id"),
            inverseJoinColumns = @JoinColumn(name = "programmer_id")
    )
    private List<Programmer> programmers = new ArrayList<>();

    public void addGame(Game game) {
        games.add(game);
        game.setPc(this);
    }

    public void addProgrammer(Programmer prog) {
        programmers.add(prog);
    }
}
