package com.musique.management.mapper;

import com.musique.management.dto.ChansonDto;
import com.musique.management.entity.Chanson;

public class ChansonMapper {

    public static ChansonDto toDto(Chanson chanson) {

        if (chanson == null) {
            return null;
        }

        return ChansonDto.builder()
                .id(chanson.getId())
                .titre(chanson.getTitre())
                .duree(chanson.getDuree())
                .genre(chanson.getGenre())
                .fichierAudioUrl(chanson.getFichierAudioUrl())
                .imageUrl(chanson.getImageUrl())
                .albumId(
                        chanson.getAlbum() != null
                                ? chanson.getAlbum().getId()
                                : null
                )
                .build();
    }

    public static Chanson toEntity(ChansonDto dto) {

        if (dto == null) {
            return null;
        }

        return Chanson.builder()
                .id(dto.getId())
                .titre(dto.getTitre())
                .duree(dto.getDuree())
                .genre(dto.getGenre())
                .fichierAudioUrl(dto.getFichierAudioUrl())
                .imageUrl(dto.getImageUrl())
                .build();
    }
}