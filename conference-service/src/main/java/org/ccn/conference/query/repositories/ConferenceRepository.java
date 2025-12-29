package org.ccn.conference.query.repositories;

import org.ccn.conference.query.entities.ConferenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConferenceRepository extends JpaRepository<ConferenceEntity, String> {
    List<ConferenceEntity> findByTitleContainingIgnoreCase(String title);
}

