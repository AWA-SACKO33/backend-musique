package com.musique.management.service.interfaces.impl;
import com.musique.management.dto.AlbumDto;
import com.musique.management.dto.ArtisteDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ArtisteService {

    // Nouvelle méthode avec fichier (celle qui manquait !)
    ArtisteDto createArtiste(ArtisteDto artisteDto, MultipartFile photo);

    // Ancienne méthode conservée
    ArtisteDto createArtiste(ArtisteDto artisteDto);

    ArtisteDto getArtisteById(Long id);
    List<ArtisteDto> getAllArtistes();
    List<AlbumDto> getAlbumsByArtist(Long artistId);
    ArtisteDto updateArtiste(Long id, ArtisteDto artisteDto);
    void deleteArtiste(Long id);
}