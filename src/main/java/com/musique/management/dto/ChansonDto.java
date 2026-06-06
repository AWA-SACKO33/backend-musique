package com.musique.management.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChansonDto {

    private Long id;

    private String titre;

    private String duree;

    private String genre;

    private Long albumId;

    private String fichierAudioUrl;

    private String imageUrl;
}
