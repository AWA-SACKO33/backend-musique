package com.musique.management.controller;

import com.musique.management.dto.AlbumDto;
import com.musique.management.service.interfaces.impl.AlbumService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/albums")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AlbumController {

    private final AlbumService albumService;

    @PostMapping
    public AlbumDto createAlbum(@RequestBody AlbumDto albumDto) {
        return albumService.createAlbum(albumDto);
    }

    @GetMapping("/{id}")
    public AlbumDto getAlbumById(@PathVariable Long id) {
        return albumService.getAlbumById(id);
    }

    @GetMapping
    public List<AlbumDto> getAllAlbums() {
        return albumService.getAllAlbums();
    }

    @PutMapping("/{id}")
    public AlbumDto updateAlbum(
            @PathVariable Long id,
            @RequestBody AlbumDto albumDto) {

        return albumService.updateAlbum(id, albumDto);
    }

    @DeleteMapping("/{id}")
    public void deleteAlbum(@PathVariable Long id) {
        albumService.deleteAlbum(id);
    }
}
