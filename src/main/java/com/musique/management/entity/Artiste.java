package com.musique.management.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;


@Entity
@Table(name = "artistes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder


public class Artiste {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    private String prenom;

    private String nationalite;

    private LocalDate dateNaissance;

    private String photoUrl;


    @OneToMany(mappedBy = "artiste", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Album> albums;

}
