package org.ccn.keynote.query.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.ccn.common.dto.KeynoteDTO;
import org.ccn.common.queries.keynote.GetAllKeynotesQuery;
import org.ccn.common.queries.keynote.GetKeynoteQuery;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/keynotes")
@RequiredArgsConstructor
@Slf4j
public class KeynoteQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<KeynoteDTO>> getAllKeynotes() {
        log.info("Getting all keynotes");
        return queryGateway.query(
                new GetAllKeynotesQuery(),
                ResponseTypes.multipleInstancesOf(KeynoteDTO.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<KeynoteDTO>> getKeynote(@PathVariable String id) {
        log.info("Getting keynote by id: {}", id);
        return queryGateway.query(
                new GetKeynoteQuery(id),
                ResponseTypes.instanceOf(KeynoteDTO.class)
        ).thenApply(keynote -> {
            if (keynote != null) {
                return ResponseEntity.ok(keynote);
            }
            return ResponseEntity.notFound().build();
        });
    }
}

