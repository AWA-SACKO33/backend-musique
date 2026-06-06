package com.musique.management.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlbumDto {

    private Long id;

    private String titre;

    private String description;

    private LocalDate dateSortie;

    private Long artisteId;

    private String imageUrl;
}