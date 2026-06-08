package com.musique.management.repository;

import com.musique.management.entity.Chanson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChansonRepository extends JpaRepository<Chanson, Long> {

    List<Chanson> findByAlbumId(Long albumId);   // <-- AJOUTE ICI
}