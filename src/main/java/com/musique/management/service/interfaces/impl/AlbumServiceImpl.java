package com.musique.management.service.interfaces.impl;

import com.musique.management.dto.AlbumDto;
import com.musique.management.dto.ChansonDto;
import com.musique.management.entity.Album;
import com.musique.management.entity.Artiste;
import com.musique.management.entity.Chanson;
import com.musique.management.mapper.AlbumMapper;
import com.musique.management.mapper.ChansonMapper;
import com.musique.management.repository.AlbumRepository;
import com.musique.management.repository.ArtisteRepository;
import com.musique.management.repository.ChansonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AlbumServiceImpl implements AlbumService {

    private final AlbumRepository albumRepository;
    private final ArtisteRepository artisteRepository;
    private final ChansonRepository chansonRepository;

    @Override
    public AlbumDto createAlbum(AlbumDto albumDto, MultipartFile image) {
        Album album = AlbumMapper.toEntity(albumDto);
        if (image != null && !image.isEmpty()) {
            String fileName = UUID.randomUUID().toString() + "_" + image.getOriginalFilename();
            Path uploadDir = Paths.get("uploads/albums");
            try {
                Files.createDirectories(uploadDir);
                Files.copy(image.getInputStream(), uploadDir.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
                album.setImageUrl("/uploads/albums/" + fileName);
            } catch (IOException e) {
                throw new RuntimeException("Erreur lors de l'enregistrement de l'image", e);
            }
        }
        Artiste artiste = artisteRepository.findById(albumDto.getArtisteId())
                .orElseThrow(() -> new RuntimeException("Artiste introuvable"));
        album.setArtiste(artiste);
        Album savedAlbum = albumRepository.save(album);
        return AlbumMapper.toDto(savedAlbum);
    }

    @Override
    public AlbumDto createAlbum(AlbumDto albumDto) {
        return createAlbum(albumDto, null);
    }

    @Override
    public AlbumDto getAlbumById(Long id) {
        Album album = albumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Album introuvable"));
        return AlbumMapper.toDto(album);
    }

    @Override
    public List<ChansonDto> getChansonsByAlbum(Long albumId) {
        List<Chanson> chansons = chansonRepository.findByAlbumId(albumId);
        return chansons.stream()
                .map(ChansonMapper::toDto)
                .toList();
    }

    @Override
    public List<AlbumDto> getAllAlbums() {
        return albumRepository.findAll()
                .stream()
                .map(AlbumMapper::toDto)
                .toList();
    }

    @Override
    public AlbumDto updateAlbum(Long id, AlbumDto albumDto) {
        Album album = albumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Album introuvable"));
        album.setTitre(albumDto.getTitre());
        album.setDescription(albumDto.getDescription());
        album.setDateSortie(albumDto.getDateSortie());
        album.setImageUrl(albumDto.getImageUrl());
        return AlbumMapper.toDto(albumRepository.save(album));
    }

    @Override
    public void deleteAlbum(Long id) {
        albumRepository.deleteById(id);
    }
}