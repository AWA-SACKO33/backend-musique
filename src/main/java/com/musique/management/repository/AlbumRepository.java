package com.musique.management.repository;

import com.musique.management.entity.Album;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlbumRepository extends JpaRepository<Album, Long> {

    List<Album> findByArtisteId(Long artistId);   // <-- AJOUTE CETTE LIGNE
}