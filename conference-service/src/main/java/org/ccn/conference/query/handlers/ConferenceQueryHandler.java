package org.ccn.conference.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryHandler;
import org.ccn.common.dto.ConferenceDTO;
import org.ccn.common.queries.conference.GetAllConferencesQuery;
import org.ccn.common.queries.conference.GetConferenceQuery;
import org.ccn.conference.query.entities.ConferenceEntity;
import org.ccn.conference.query.repositories.ConferenceRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ConferenceQueryHandler {

    private final ConferenceRepository conferenceRepository;

    @QueryHandler
    public ConferenceDTO handle(GetConferenceQuery query) {
        log.info("Handling GetConferenceQuery: {}", query.getId());

        return conferenceRepository.findById(query.getId())
                .map(this::toDTO)
                .orElse(null);
    }

    @QueryHandler
    public java.util.List<ConferenceDTO> handle(GetAllConferencesQuery query) {
        log.info("Handling GetAllConferencesQuery");

        return conferenceRepository.findAll().stream()
                .map(this::toDTO)
                .collect(java.util.stream.Collectors.toList());
    }

    private ConferenceDTO toDTO(ConferenceEntity entity) {
        return ConferenceDTO.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .type(entity.getType())
                .date(entity.getDate())
                .duration(entity.getDuration())
                .registeredCount(entity.getRegisteredCount())
                .score(entity.getScore())
                .build();
    }
}
