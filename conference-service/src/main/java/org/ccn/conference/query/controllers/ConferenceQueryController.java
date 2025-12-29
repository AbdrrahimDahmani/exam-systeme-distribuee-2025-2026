package org.ccn.conference.query.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.ccn.common.dto.ConferenceDTO;
import org.ccn.common.queries.conference.GetAllConferencesQuery;
import org.ccn.common.queries.conference.GetConferenceQuery;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/conferences")
@RequiredArgsConstructor
@Slf4j
public class ConferenceQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<ConferenceDTO>> getAllConferences() {
        log.info("Getting all conferences");
        return queryGateway.query(
                new GetAllConferencesQuery(),
                ResponseTypes.multipleInstancesOf(ConferenceDTO.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<ConferenceDTO>> getConference(@PathVariable String id) {
        log.info("Getting conference by id: {}", id);
        return queryGateway.query(
                new GetConferenceQuery(id),
                ResponseTypes.instanceOf(ConferenceDTO.class)
        ).thenApply(conference -> {
            if (conference != null) {
                return ResponseEntity.ok(conference);
            }
            return ResponseEntity.notFound().build();
        });
    }
}

