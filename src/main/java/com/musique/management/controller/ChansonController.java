package com.musique.management.controller;

import com.musique.management.dto.ChansonDto;
import com.musique.management.service.interfaces.impl.ChansonService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/api/chansons")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ChansonController {

    private final ChansonService chansonService;

    // Création multipart (fichier audio)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ChansonDto createChanson(
            @RequestParam("titre") String titre,
            @RequestParam("albumId") Long albumId,
            @RequestParam(value = "fichierAudio", required = false) MultipartFile fichierAudio) {
        ChansonDto chansonDto = new ChansonDto();
        chansonDto.setTitre(titre);
        chansonDto.setAlbumId(albumId);
        return chansonService.createChanson(chansonDto, fichierAudio);
    }

    // Création JSON (conservée)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ChansonDto createChansonJson(@RequestBody ChansonDto chansonDto) {
        return chansonService.createChanson(chansonDto);
    }

    @GetMapping("/{id}")
    public ChansonDto getChansonById(@PathVariable Long id) {
        return chansonService.getChansonById(id);
    }

    @GetMapping
    public List<ChansonDto> getAllChansons() {
        return chansonService.getAllChansons();
    }

    @PutMapping("/{id}")
    public ChansonDto updateChanson(@PathVariable Long id, @RequestBody ChansonDto chansonDto) {
        return chansonService.updateChanson(id, chansonDto);
    }

    @DeleteMapping("/{id}")
    public void deleteChanson(@PathVariable Long id) {
        chansonService.deleteChanson(id);
    }

    // ========== LECTURE / TÉLÉCHARGEMENT DU FICHIER AUDIO ==========
    @GetMapping("/{id}/download")
    public ResponseEntity<InputStreamResource> downloadChanson(@PathVariable Long id) throws FileNotFoundException {
        // Récupère la chanson
        ChansonDto chanson = chansonService.getChansonById(id);
        if (chanson == null || chanson.getFichierAudioUrl() == null) {
            return ResponseEntity.notFound().build();
        }

        // Chemin complet du fichier
        String filePath = Paths.get(chanson.getFichierAudioUrl().replaceFirst("^/uploads/", "uploads/")).toString();
        FileInputStream fileStream = new FileInputStream(filePath);

        // Détermine le type MIME
        MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;
        if (filePath.endsWith(".mp3")) {
            mediaType = MediaType.parseMediaType("audio/mpeg");
        } else if (filePath.endsWith(".wav")) {
            mediaType = MediaType.parseMediaType("audio/wav");
        }

        // Aucun en‑tête Content-Disposition pour permettre la lecture directe
        // Le téléchargement reste possible côté front‑end via blob
        return ResponseEntity.ok()
                .contentType(mediaType)
                .body(new InputStreamResource(fileStream));
    }
}