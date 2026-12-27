package com.example.alerteyebackend.Repository.Models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(length = 36)
    private String id;
    private String FullName;
    @Column(unique = true, nullable = false)
    private String email;
    @Column( nullable = true)
    private String password;
    private String googleSubId;
    @Column(nullable = false)
    private  String provider;
    private LocalDateTime  createdAt ;
    protected void onCreate(){
        this.createdAt=LocalDateTime.now();
    }
}
