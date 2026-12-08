package tn.f1.driver;

import jakarta.persistence.*;

@Entity
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int carNumber;
    private String team;

    public Driver() {}
    public Driver(String name, int carNumber, String team) {
        this.name = name;
        this.carNumber = carNumber;
        this.team = team;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getCarNumber() { return carNumber; }
    public String getTeam() { return team; }
}