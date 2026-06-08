package com.musique.management.service.interfaces.impl;

import com.musique.management.dto.ChansonDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ChansonService {

    // Nouvelle méthode avec fichier audio
    ChansonDto createChanson(ChansonDto chansonDto, MultipartFile fichierAudio);

    // Ancienne méthode (conservée)
    ChansonDto createChanson(ChansonDto chansonDto);

    ChansonDto getChansonById(Long id);

    List<ChansonDto> getAllChansons();

    ChansonDto updateChanson(Long id, ChansonDto chansonDto);

    void deleteChanson(Long id);
}