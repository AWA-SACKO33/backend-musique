package com.musique.management.repository;

import com.musique.management.entity.Artiste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ArtisteRepository extends JpaRepository<Artiste, Long> {

}
