package com.musique.management.service.interfaces.impl;

import com.musique.management.dto.ChansonDto;
import com.musique.management.entity.Album;
import com.musique.management.entity.Chanson;
import com.musique.management.mapper.ChansonMapper;
import com.musique.management.repository.AlbumRepository;
import com.musique.management.repository.ChansonRepository;
import com.musique.management.service.interfaces.impl.ChansonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChansonServiceImpl implements ChansonService {

    private final ChansonRepository chansonRepository;
    private final AlbumRepository albumRepository;

    @Override
    public ChansonDto createChanson(ChansonDto chansonDto) {

        Chanson chanson = ChansonMapper.toEntity(chansonDto);

        Album album = albumRepository.findById(chansonDto.getAlbumId())
                .orElseThrow(() -> new RuntimeException("Album introuvable"));

        chanson.setAlbum(album);

        Chanson savedChanson = chansonRepository.save(chanson);

        return ChansonMapper.toDto(savedChanson);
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

        return ChansonMapper.toDto(
                chansonRepository.save(chanson)
        );
    }

    @Override
    public void deleteChanson(Long id) {

        chansonRepository.deleteById(id);
    }
}
