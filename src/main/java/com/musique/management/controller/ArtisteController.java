package com.musique.management.controller;

import com.musique.management.dto.ArtisteDto;
import com.musique.management.service.interfaces.impl.ArtisteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artistes")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ArtisteController {

    private final ArtisteService artisteService;

    @PostMapping
    public ArtisteDto createArtiste(@RequestBody ArtisteDto artisteDto) {
        return artisteService.createArtiste(artisteDto);
    }

    @GetMapping("/{id}")
    public ArtisteDto getArtisteById(@PathVariable Long id) {
        return artisteService.getArtisteById(id);
    }

    @GetMapping
    public List<ArtisteDto> getAllArtistes() {
        return artisteService.getAllArtistes();
    }

    @PutMapping("/{id}")
    public ArtisteDto updateArtiste(
            @PathVariable Long id,
            @RequestBody ArtisteDto artisteDto) {

        return artisteService.updateArtiste(id, artisteDto);
    }

    @DeleteMapping("/{id}")
    public void deleteArtiste(@PathVariable Long id) {
        artisteService.deleteArtiste(id);
    }
}