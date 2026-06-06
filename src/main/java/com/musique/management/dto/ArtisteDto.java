package com.musique.management.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArtisteDto {

    private Long id;

    private String nom;

    private String prenom;

    private String nationalite;

    private LocalDate dateNaissance;

    private String photoUrl;
}
