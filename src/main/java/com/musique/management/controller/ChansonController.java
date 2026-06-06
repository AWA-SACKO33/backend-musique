package com.musique.management.controller;

import com.musique.management.dto.ChansonDto;
import com.musique.management.service.interfaces.impl.ChansonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chansons")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ChansonController {

    private final ChansonService chansonService;

    @PostMapping
    public ChansonDto createChanson(@RequestBody ChansonDto chansonDto) {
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
    public ChansonDto updateChanson(
            @PathVariable Long id,
            @RequestBody ChansonDto chansonDto) {

        return chansonService.updateChanson(id, chansonDto);
    }

    @DeleteMapping("/{id}")
    public void deleteChanson(@PathVariable Long id) {
        chansonService.deleteChanson(id);
    }
}