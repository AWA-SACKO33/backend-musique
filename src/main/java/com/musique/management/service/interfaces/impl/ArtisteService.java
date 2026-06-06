package com.musique.management.service.interfaces.impl;

import com.musique.management.dto.ArtisteDto;

import java.util.List;

public interface ArtisteService {

    ArtisteDto createArtiste(ArtisteDto artisteDto);

    ArtisteDto getArtisteById(Long id);

    List<ArtisteDto> getAllArtistes();

    ArtisteDto updateArtiste(Long id, ArtisteDto artisteDto);

    void deleteArtiste(Long id);
}