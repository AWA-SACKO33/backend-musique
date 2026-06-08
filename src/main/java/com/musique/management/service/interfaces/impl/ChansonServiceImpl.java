package com.musique.management.service.interfaces.impl;

import com.musique.management.dto.ChansonDto;
import com.musique.management.entity.Album;
import com.musique.management.entity.Chanson;
import com.musique.management.mapper.ChansonMapper;
import com.musique.management.repository.AlbumRepository;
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
public class ChansonServiceImpl implements ChansonService {

    private final ChansonRepository chansonRepository;
    private final AlbumRepository albumRepository;

    // ----- Nouvelle méthode avec fichier audio -----
    @Override
    public ChansonDto createChanson(ChansonDto chansonDto, MultipartFile fichierAudio) {
        Chanson chanson = ChansonMapper.toEntity(chansonDto);

        // Gestion du fichier audio
        if (fichierAudio != null && !fichierAudio.isEmpty()) {
            String fileName = UUID.randomUUID().toString() + "_" + fichierAudio.getOriginalFilename();
            Path uploadDir = Paths.get("uploads/audios");
            try {
                Files.createDirectories(uploadDir);
                Files.copy(fichierAudio.getInputStream(), uploadDir.resolve(fileName),
                        StandardCopyOption.REPLACE_EXISTING);
                chanson.setFichierAudioUrl("/uploads/audios/" + fileName);
            } catch (IOException e) {
                throw new RuntimeException("Erreur lors de l'enregistrement du fichier audio", e);
            }
        }

        // Association avec l'album
        Album album = albumRepository.findById(chansonDto.getAlbumId())
                .orElseThrow(() -> new RuntimeException("Album introuvable"));
        chanson.setAlbum(album);

        Chanson savedChanson = chansonRepository.save(chanson);
        return ChansonMapper.toDto(savedChanson);
    }

    // ----- Ancienne méthode (conservée) -----
    @Override
    public ChansonDto createChanson(ChansonDto chansonDto) {
        return createChanson(chansonDto, null);
    }

    @Override
    public ChansonDto getChansonById(Long id) {
        Chanson chanson = chansonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chanson introuvable"));
        return ChansonMapper.toDto(chanson);
    }

    @Override
    public List<ChansonDto> getAllChansons() {
        return chansonRepository.findAll()
                .stream()
                .map(ChansonMapper::toDto)
                .toList();
    }

    @Override
    public ChansonDto updateChanson(Long id, ChansonDto chansonDto) {
        Chanson chanson = chansonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chanson introuvable"));

        chanson.setTitre(chansonDto.getTitre());
        chanson.setDuree(chansonDto.getDuree());
        chanson.setGenre(chansonDto.getGenre());
        chanson.setFichierAudioUrl(chansonDto.getFichierAudioUrl());
        chanson.setImageUrl(chansonDto.getImageUrl());

        return ChansonMapper.toDto(chansonRepository.save(chanson));
    }

    @Override
    public void deleteChanson(Long id) {
        chansonRepository.deleteById(id);
    }
}