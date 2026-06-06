package com.musique.management.mapper;

import com.musique.management.dto.ArtisteDto;
import com.musique.management.entity.Artiste;

public class ArtisteMapper {

    public static ArtisteDto toDto(Artiste artiste) {

        if (artiste == null) {
            return null;
        }

        return ArtisteDto.builder()
                .id(artiste.getId())
                .nom(artiste.getNom())
                .prenom(artiste.getPrenom())
                .nationalite(artiste.getNationalite())
                .dateNaissance(artiste.getDateNaissance())
                .photoUrl(artiste.getPhotoUrl())
                .build();
    }

    public static Artiste toEntity(ArtisteDto dto) {

        if (dto == null) {
            return null;
        }

        return Artiste.builder()
                .id(dto.getId())
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .nationalite(dto.getNationalite())
                .dateNaissance(dto.getDateNaissance())
                .photoUrl(dto.getPhotoUrl())
                .build();
    }
}