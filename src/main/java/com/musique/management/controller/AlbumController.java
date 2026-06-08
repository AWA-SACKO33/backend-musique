package com.musique.management.controller;

import com.musique.management.dto.AlbumDto;
import com.musique.management.dto.ChansonDto;
import com.musique.management.service.interfaces.impl.AlbumService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/albums")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AlbumController {

    private final AlbumService albumService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public AlbumDto createAlbum(
            @RequestParam("titre") String titre,
            @RequestParam("artisteId") Long artisteId,
            @RequestParam(value = "image", required = false) MultipartFile image) {
        AlbumDto albumDto = new AlbumDto();
        albumDto.setTitre(titre);
        albumDto.setArtisteId(artisteId);
        return albumService.createAlbum(albumDto, image);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public AlbumDto createAlbumJson(@RequestBody AlbumDto albumDto) {
        return albumService.createAlbum(albumDto);
    }

    @GetMapping("/{id}")
    public AlbumDto getAlbumById(@PathVariable Long id) {
        return albumService.getAlbumById(id);
    }

    @GetMapping("/{id}/chansons")
    public List<ChansonDto> getChansonsByAlbum(@PathVariable Long id) {
        return albumService.getChansonsByAlbum(id);
    }

    @GetMapping
    public List<AlbumDto> getAllAlbums() {
        return albumService.getAllAlbums();
    }

    @PutMapping("/{id}")
    public AlbumDto updateAlbum(@PathVariable Long id, @RequestBody AlbumDto albumDto) {
        return albumService.updateAlbum(id, albumDto);
    }

    @DeleteMapping("/{id}")
    public void deleteAlbum(@PathVariable Long id) {
        albumService.deleteAlbum(id);
    }
}