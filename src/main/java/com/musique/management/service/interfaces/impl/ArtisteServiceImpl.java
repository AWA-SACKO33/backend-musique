package com.musique.management.service.interfaces.impl;

import com.musique.management.dto.ArtisteDto;
import com.musique.management.entity.Artiste;
import com.musique.management.mapper.ArtisteMapper;
import com.musique.management.repository.ArtisteRepository;
import com.musique.management.service.interfaces.impl.ArtisteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtisteServiceImpl implements ArtisteService {

    private final ArtisteRepository artisteRepository;

    @Override
    public ArtisteDto createArtiste(ArtisteDto artisteDto) {

        Artiste artiste = ArtisteMapper.toEntity(artisteDto);

        Artiste savedArtiste = artisteRepository.save(artiste);

        return ArtisteMapper.toDto(savedArtiste);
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
