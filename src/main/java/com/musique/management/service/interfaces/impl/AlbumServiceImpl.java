package com.musique.management.service.interfaces.impl;

import com.musique.management.dto.AlbumDto;
import com.musique.management.entity.Album;
import com.musique.management.entity.Artiste;
import com.musique.management.mapper.AlbumMapper;
import com.musique.management.repository.AlbumRepository;
import com.musique.management.repository.ArtisteRepository;
import com.musique.management.service.interfaces.impl.AlbumService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlbumServiceImpl implements AlbumService {

    private final AlbumRepository albumRepository;
    private final ArtisteRepository artisteRepository;

    @Override
    public AlbumDto createAlbum(AlbumDto albumDto) {

        Album album = AlbumMapper.toEntity(albumDto);

        Artiste artiste = artisteRepository.findById(albumDto.getArtisteId())
                .orElseThrow(() -> new RuntimeException("Artiste introuvable"));

        album.setArtiste(artiste);

        Album savedAlbum = albumRepository.save(album);

        return AlbumMapper.toDto(savedAlbum);
    }

    @Override
    public AlbumDto getAlbumById(Long id) {

        Album album = albumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Album introuvable"));

        return AlbumMapper.toDto(album);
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

        return AlbumMapper.toDto(
                albumRepository.save(album)
        );
    }

    @Override
    public void deleteAlbum(Long id) {

        albumRepository.deleteById(id);
    }
}
