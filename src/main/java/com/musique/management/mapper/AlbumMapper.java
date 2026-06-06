package com.musique.management.mapper;

import com.musique.management.dto.AlbumDto;
import com.musique.management.entity.Album;

public class AlbumMapper {

    public static AlbumDto toDto(Album album) {

        if (album == null) {
            return null;
        }

        return AlbumDto.builder()
                .id(album.getId())
                .titre(album.getTitre())
                .description(album.getDescription())
                .dateSortie(album.getDateSortie())
                .imageUrl(album.getImageUrl())
                .artisteId(
                        album.getArtiste() != null
                                ? album.getArtiste().getId()
                                : null
                )
                .build();
    }

    public static Album toEntity(AlbumDto dto) {

        if (dto == null) {
            return null;
        }

        return Album.builder()
                .id(dto.getId())
                .titre(dto.getTitre())
                .description(dto.getDescription())
                .dateSortie(dto.getDateSortie())
                .imageUrl(dto.getImageUrl())
                .build();
    }
}