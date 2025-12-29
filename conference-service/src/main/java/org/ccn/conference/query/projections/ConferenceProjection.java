package org.ccn.conference.query.projections;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.ccn.common.events.conference.ConferenceCreatedEvent;
import org.ccn.common.events.conference.ConferenceDeletedEvent;
import org.ccn.common.events.conference.ConferenceUpdatedEvent;
import org.ccn.conference.query.entities.ConferenceEntity;
import org.ccn.conference.query.repositories.ConferenceRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ConferenceProjection {

    private final ConferenceRepository conferenceRepository;

    @EventHandler
    public void on(ConferenceCreatedEvent event) {
        log.info("Projecting ConferenceCreatedEvent: {}", event.getId());

        ConferenceEntity entity = ConferenceEntity.builder()
                .id(event.getId())
                .title(event.getTitle())
                .type(event.getType())
                .date(event.getDate())
                .duration(event.getDuration())
                .registeredCount(event.getRegisteredCount())
                .score(event.getScore())
                .build();

        conferenceRepository.save(entity);
    }

    @EventHandler
    public void on(ConferenceUpdatedEvent event) {
        log.info("Projecting ConferenceUpdatedEvent: {}", event.getId());

        conferenceRepository.findById(event.getId()).ifPresent(entity -> {
            entity.setTitle(event.getTitle());
            entity.setType(event.getType());
            entity.setDate(event.getDate());
            entity.setDuration(event.getDuration());
            entity.setRegisteredCount(event.getRegisteredCount());
            entity.setScore(event.getScore());
            conferenceRepository.save(entity);
        });
    }

    @EventHandler
    public void on(ConferenceDeletedEvent event) {
        log.info("Projecting ConferenceDeletedEvent: {}", event.getId());
        conferenceRepository.deleteById(event.getId());
    }
}

