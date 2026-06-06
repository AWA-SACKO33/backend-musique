package com.musique.management.service.interfaces.impl;

import com.musique.management.dto.ChansonDto;

import java.util.List;

public interface ChansonService {

    ChansonDto createChanson(ChansonDto chansonDto);

    ChansonDto getChansonById(Long id);

    List<ChansonDto> getAllChansons();

    ChansonDto updateChanson(Long id, ChansonDto chansonDto);

    void deleteChanson(Long id);
}