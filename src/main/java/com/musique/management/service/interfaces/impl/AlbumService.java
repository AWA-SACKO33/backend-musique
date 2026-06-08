package com.musique.management.service.interfaces.impl;

import com.musique.management.dto.AlbumDto;
import com.musique.management.dto.ChansonDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AlbumService {
    AlbumDto createAlbum(AlbumDto albumDto, MultipartFile image);
    AlbumDto createAlbum(AlbumDto albumDto);
    AlbumDto getAlbumById(Long id);
    List<ChansonDto> getChansonsByAlbum(Long albumId);
    List<AlbumDto> getAllAlbums();
    AlbumDto updateAlbum(Long id, AlbumDto albumDto);
    void deleteAlbum(Long id);
}