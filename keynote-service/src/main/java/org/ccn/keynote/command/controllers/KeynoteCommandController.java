package org.ccn.keynote.command.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.ccn.common.commands.keynote.CreateKeynoteCommand;
import org.ccn.common.commands.keynote.DeleteKeynoteCommand;
import org.ccn.common.commands.keynote.UpdateKeynoteCommand;
import org.ccn.common.dto.KeynoteDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/keynotes/commands")
@RequiredArgsConstructor
@Slf4j
public class KeynoteCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> createKeynote(@Valid @RequestBody KeynoteDTO keynoteDTO) {
        String id = UUID.randomUUID().toString();
        log.info("Creating keynote with id: {}", id);

        CreateKeynoteCommand command = CreateKeynoteCommand.builder()
                .id(id)
                .name(keynoteDTO.getName())
                .firstName(keynoteDTO.getFirstName())
                .email(keynoteDTO.getEmail())
                .function(keynoteDTO.getFunction())
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.status(HttpStatus.CREATED).body(id));
    }

    @PutMapping("/{id}")
    public CompletableFuture<ResponseEntity<String>> updateKeynote(
            @PathVariable String id,
            @Valid @RequestBody KeynoteDTO keynoteDTO) {
        log.info("Updating keynote with id: {}", id);

        UpdateKeynoteCommand command = UpdateKeynoteCommand.builder()
                .id(id)
                .name(keynoteDTO.getName())
                .firstName(keynoteDTO.getFirstName())
                .email(keynoteDTO.getEmail())
                .function(keynoteDTO.getFunction())
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok(id));
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<ResponseEntity<Void>> deleteKeynote(@PathVariable String id) {
        log.info("Deleting keynote with id: {}", id);

        DeleteKeynoteCommand command = DeleteKeynoteCommand.builder()
                .id(id)
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.noContent().build());
    }
}

