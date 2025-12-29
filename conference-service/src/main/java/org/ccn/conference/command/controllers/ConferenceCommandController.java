package org.ccn.conference.command.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.ccn.common.commands.conference.CreateConferenceCommand;
import org.ccn.common.commands.conference.DeleteConferenceCommand;
import org.ccn.common.commands.conference.UpdateConferenceCommand;
import org.ccn.common.dto.ConferenceDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/conferences/commands")
@RequiredArgsConstructor
@Slf4j
public class ConferenceCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> createConference(@Valid @RequestBody ConferenceDTO conferenceDTO) {
        String id = UUID.randomUUID().toString();
        log.info("Creating conference with id: {}", id);

        CreateConferenceCommand command = CreateConferenceCommand.builder()
                .id(id)
                .title(conferenceDTO.getTitle())
                .type(conferenceDTO.getType())
                .date(conferenceDTO.getDate())
                .duration(conferenceDTO.getDuration())
                .registeredCount(conferenceDTO.getRegisteredCount() != null ? conferenceDTO.getRegisteredCount() : 0)
                .score(conferenceDTO.getScore() != null ? conferenceDTO.getScore() : 0.0)
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.status(HttpStatus.CREATED).body(id));
    }

    @PutMapping("/{id}")
    public CompletableFuture<ResponseEntity<String>> updateConference(
            @PathVariable String id,
            @Valid @RequestBody ConferenceDTO conferenceDTO) {
        log.info("Updating conference with id: {}", id);

        UpdateConferenceCommand command = UpdateConferenceCommand.builder()
                .id(id)
                .title(conferenceDTO.getTitle())
                .type(conferenceDTO.getType())
                .date(conferenceDTO.getDate())
                .duration(conferenceDTO.getDuration())
                .registeredCount(conferenceDTO.getRegisteredCount())
                .score(conferenceDTO.getScore())
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok(id));
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<ResponseEntity<Void>> deleteConference(@PathVariable String id) {
        log.info("Deleting conference with id: {}", id);

        DeleteConferenceCommand command = DeleteConferenceCommand.builder()
                .id(id)
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.noContent().build());
    }
}

