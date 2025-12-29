package org.ccn.keynote.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryHandler;
import org.ccn.common.dto.KeynoteDTO;
import org.ccn.common.queries.keynote.GetAllKeynotesQuery;
import org.ccn.common.queries.keynote.GetKeynoteQuery;
import org.ccn.keynote.query.entities.KeynoteEntity;
import org.ccn.keynote.query.repositories.KeynoteRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class KeynoteQueryHandler {

    private final KeynoteRepository keynoteRepository;

    @QueryHandler
    public KeynoteDTO handle(GetKeynoteQuery query) {
        log.info("Handling GetKeynoteQuery: {}", query.getId());

        return keynoteRepository.findById(query.getId())
                .map(this::toDTO)
                .orElse(null);
    }

    @QueryHandler
    public List<KeynoteDTO> handle(GetAllKeynotesQuery query) {
        log.info("Handling GetAllKeynotesQuery");

        return keynoteRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private KeynoteDTO toDTO(KeynoteEntity entity) {
        return KeynoteDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .firstName(entity.getFirstName())
                .email(entity.getEmail())
                .function(entity.getFunction())
                .build();
    }
}

