package com.musique.management.repository;

import com.musique.management.entity.Chanson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ChansonRepository extends JpaRepository<Chanson, Long> {

}
