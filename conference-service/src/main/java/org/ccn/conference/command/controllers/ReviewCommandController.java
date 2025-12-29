package org.ccn.conference.command.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.ccn.common.commands.review.CreateReviewCommand;
import org.ccn.common.commands.review.DeleteReviewCommand;
import org.ccn.common.commands.review.UpdateReviewCommand;
import org.ccn.common.dto.ReviewDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/reviews/commands")
@RequiredArgsConstructor
@Slf4j
public class ReviewCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> createReview(@Valid @RequestBody ReviewDTO reviewDTO) {
        String id = UUID.randomUUID().toString();
        log.info("Creating review with id: {} for conference: {}", id, reviewDTO.getConferenceId());

        CreateReviewCommand command = CreateReviewCommand.builder()
                .id(id)
                .conferenceId(reviewDTO.getConferenceId())
                .date(reviewDTO.getDate() != null ? reviewDTO.getDate() : LocalDate.now())
                .text(reviewDTO.getText())
                .stars(reviewDTO.getStars())
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.status(HttpStatus.CREATED).body(id));
    }

    @PutMapping("/{id}")
    public CompletableFuture<ResponseEntity<String>> updateReview(
            @PathVariable String id,
            @Valid @RequestBody ReviewDTO reviewDTO) {
        log.info("Updating review with id: {}", id);

        UpdateReviewCommand command = UpdateReviewCommand.builder()
                .id(id)
                .conferenceId(reviewDTO.getConferenceId())
                .date(reviewDTO.getDate())
                .text(reviewDTO.getText())
                .stars(reviewDTO.getStars())
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok(id));
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<ResponseEntity<Void>> deleteReview(@PathVariable String id) {
        log.info("Deleting review with id: {}", id);

        DeleteReviewCommand command = DeleteReviewCommand.builder()
                .id(id)
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.noContent().build());
    }
}

