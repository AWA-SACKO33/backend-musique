package com.musique.management.service.interfaces.impl;

import com.musique.management.dto.AlbumDto;

import java.util.List;

public interface AlbumService {

    AlbumDto createAlbum(AlbumDto albumDto);

    AlbumDto getAlbumById(Long id);

    List<AlbumDto> getAllAlbums();

    AlbumDto updateAlbum(Long id, AlbumDto albumDto);

    void deleteAlbum(Long id);
}