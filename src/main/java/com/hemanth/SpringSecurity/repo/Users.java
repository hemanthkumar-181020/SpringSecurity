package com.hemanth.SpringSecurity.repo;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class Users {
    @Id
    private Integer id;

    private String username;

    private String password;

    // Constructors
    public Users() {}

    public Users(Integer id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    // Getters & Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
