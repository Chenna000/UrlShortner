package com.urlShortnerBackEnd.models;

//import org.springframework.boot.autoconfigure.domain.EntityScan;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true,nullable = false)
    private String email;
    @Column(nullable = false)
    private String username;
    @Column(nullable = false)
    private String password;

    private String role = "ROLE_USER";


//    @JoinColumn(referencedColumnName = "user")
    @OneToMany(mappedBy = "user")
    private List<UrlMapping> urlMapping;

}
