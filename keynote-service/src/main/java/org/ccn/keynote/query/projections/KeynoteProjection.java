package org.ccn.keynote.query.projections;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.ccn.common.events.keynote.KeynoteCreatedEvent;
import org.ccn.common.events.keynote.KeynoteDeletedEvent;
import org.ccn.common.events.keynote.KeynoteUpdatedEvent;
import org.ccn.keynote.query.entities.KeynoteEntity;
import org.ccn.keynote.query.repositories.KeynoteRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class KeynoteProjection {

    private final KeynoteRepository keynoteRepository;

    @EventHandler
    public void on(KeynoteCreatedEvent event) {
        log.info("Projecting KeynoteCreatedEvent: {}", event.getId());

        KeynoteEntity entity = KeynoteEntity.builder()
                .id(event.getId())
                .name(event.getName())
                .firstName(event.getFirstName())
                .email(event.getEmail())
                .function(event.getFunction())
                .build();

        keynoteRepository.save(entity);
    }

    @EventHandler
    public void on(KeynoteUpdatedEvent event) {
        log.info("Projecting KeynoteUpdatedEvent: {}", event.getId());

        keynoteRepository.findById(event.getId()).ifPresent(entity -> {
            entity.setName(event.getName());
            entity.setFirstName(event.getFirstName());
            entity.setEmail(event.getEmail());
            entity.setFunction(event.getFunction());
            keynoteRepository.save(entity);
        });
    }

    @EventHandler
    public void on(KeynoteDeletedEvent event) {
        log.info("Projecting KeynoteDeletedEvent: {}", event.getId());
        keynoteRepository.deleteById(event.getId());
    }
}

