package com.musique.management.service.interfaces.impl;

import com.musique.management.dto.AlbumDto;
import com.musique.management.dto.ArtisteDto;
import com.musique.management.entity.Album;
import com.musique.management.entity.Artiste;
import com.musique.management.mapper.AlbumMapper;
import com.musique.management.mapper.ArtisteMapper;
import com.musique.management.repository.AlbumRepository;
import com.musique.management.repository.ArtisteRepository;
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
public class ArtisteServiceImpl implements ArtisteService {

    private final ArtisteRepository artisteRepository;
    private final AlbumRepository albumRepository;

    // ---------- NOUVELLE MÉTHODE AVEC FICHIER ----------
    @Override
    public ArtisteDto createArtiste(ArtisteDto artisteDto, MultipartFile photo) {
        // 1. Convertir le DTO en entité (le mapper fait déjà cela)
        Artiste artiste = ArtisteMapper.toEntity(artisteDto);

        // 2. Gérer la photo si elle est présente
        if (photo != null && !photo.isEmpty()) {
            String fileName = UUID.randomUUID().toString() + "_" + photo.getOriginalFilename();
            Path uploadDir = Paths.get("uploads/photos");
            try {
                Files.createDirectories(uploadDir);
                Files.copy(photo.getInputStream(), uploadDir.resolve(fileName),
                        StandardCopyOption.REPLACE_EXISTING);
                // Mettre à jour l'URL de la photo dans l'entité
                artiste.setPhotoUrl("/uploads/photos/" + fileName);
            } catch (IOException e) {
                throw new RuntimeException("Erreur lors de l'enregistrement de la photo", e);
            }
        }

        // 3. Sauvegarder l'artiste
        Artiste savedArtiste = artisteRepository.save(artiste);

        // 4. Retourner le DTO correspondant
        return ArtisteMapper.toDto(savedArtiste);
    }

    // ---------- ANCIENNE MÉTHODE SANS FICHIER (conservée) ----------
    @Override
    public ArtisteDto createArtiste(ArtisteDto artisteDto) {
        // On redirige vers la nouvelle méthode avec photo = null
        return createArtiste(artisteDto, null);
    }

    @Override
    public ArtisteDto getArtisteById(Long id) {
        Artiste artiste = artisteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artiste introuvable"));
        return ArtisteMapper.toDto(artiste);
    }

    @Override
    public List<ArtisteDto> getAllArtistes() {
        return artisteRepository.findAll()
                .stream()
                .map(ArtisteMapper::toDto)
                .toList();
    }

    @Override
    public List<AlbumDto> getAlbumsByArtist(Long artistId) {
        List<Album> albums = albumRepository.findByArtisteId(artistId);
        return albums.stream()
                .map(AlbumMapper::toDto)
                .toList();
    }

    @Override
    public ArtisteDto updateArtiste(Long id, ArtisteDto artisteDto) {
        Artiste artiste = artisteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artiste introuvable"));

        artiste.setNom(artisteDto.getNom());
        artiste.setPrenom(artisteDto.getPrenom());
        artiste.setNationalite(artisteDto.getNationalite());
        artiste.setDateNaissance(artisteDto.getDateNaissance());
        artiste.setPhotoUrl(artisteDto.getPhotoUrl());

        return ArtisteMapper.toDto(
                artisteRepository.save(artiste)
        );
    }

    @Override
    public void deleteArtiste(Long id) {
        artisteRepository.deleteById(id);
    }
}