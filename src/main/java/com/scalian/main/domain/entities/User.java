package com.scalian.main.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(
        name = "users",
        indexes = {
                @Index(name = "idx_users_dni", columnList = "dni")
        },
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_users_dni", columnNames = "dni")
        }
)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @Min(0)
    @Max(130)
    @Column(name = "age", nullable = false)
    private Integer age;

    @NotBlank
    @Size(min = 2, max = 2, message = "Use el código ISO de 2 letras (p. ej., ES).")
    @Column(name = "country", length = 2, nullable = false)
    private String country;

    // Nueva columna: DNI (único)
    @NotBlank
    @Size(max = 32)
    @Column(name = "dni", length = 32, nullable = false, unique = true)
    private String dni;

    public User() {}

    public User(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public User(Long id, String name, Integer age, String country, String dni) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.country = country;
        this.dni = dni;
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getAge() { return age; }
    public String getCountry() { return country; }
    public String getDni() { return dni; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAge(Integer age) { this.age = age; }
    public void setCountry(String country) { this.country = country != null ? country.toUpperCase() : null; }
    public void setDni(String dni) { this.dni = dni; }
}
