package it.unife.campusquest.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String name;

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @Column(nullable = false)
    private int points;

    @Column(unique = true, length = 20)
    private String matricola;

    protected AppUser() {
    }

    public AppUser(String name, String email, Role role) {
        this.name = name;
        this.email = email;
        this.role = role;
        this.points = 0;
    }

    public AppUser(String name, String email, String matricola) {
        this(name, email, Role.STUDENT);
        this.matricola = matricola;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Role getRole() { return role; }
    public int getPoints() { return points; }
    public void addPoints(int value) { points += value; }
}
