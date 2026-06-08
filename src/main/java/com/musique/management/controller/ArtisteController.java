package com.musique.management.controller;

import com.musique.management.dto.ArtisteDto;
import com.musique.management.dto.AlbumDto;
import com.musique.management.service.interfaces.impl.ArtisteService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/artistes")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ArtisteController {

    private final ArtisteService artisteService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ArtisteDto createArtiste(
            @RequestParam("nom") String nom,
            @RequestParam(value = "prenom", required = false) String prenom,
            @RequestParam(value = "nationalite", required = false) String nationalite,
            @RequestParam(value = "dateNaissance", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateNaissance,
            @RequestParam(value = "photo", required = false) MultipartFile photo) {

        ArtisteDto artisteDto = new ArtisteDto();
        artisteDto.setNom(nom);
        artisteDto.setPrenom(prenom);
        artisteDto.setNationalite(nationalite);
        artisteDto.setDateNaissance(dateNaissance);

        return artisteService.createArtiste(artisteDto, photo);
    }

    @GetMapping("/{id}")
    public ArtisteDto getArtisteById(@PathVariable Long id) {
        return artisteService.getArtisteById(id);
    }

    @GetMapping
    public List<ArtisteDto> getAllArtistes() {
        return artisteService.getAllArtistes();
    }
    @GetMapping("/{id}/albums")
    public List<AlbumDto> getAlbumsByArtist(@PathVariable Long id) {
        return artisteService.getAlbumsByArtist(id);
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