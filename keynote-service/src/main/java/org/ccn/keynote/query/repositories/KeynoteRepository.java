package org.ccn.keynote.query.repositories;

import org.ccn.keynote.query.entities.KeynoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KeynoteRepository extends JpaRepository<KeynoteEntity, String> {
    List<KeynoteEntity> findByNameContainingIgnoreCase(String name);
    List<KeynoteEntity> findByEmailContainingIgnoreCase(String email);
}

