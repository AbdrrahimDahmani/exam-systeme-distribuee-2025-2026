package org.ccn.conference.command.aggregates;

import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.ccn.common.commands.review.CreateReviewCommand;
import org.ccn.common.commands.review.DeleteReviewCommand;
import org.ccn.common.commands.review.UpdateReviewCommand;
import org.ccn.common.events.review.ReviewCreatedEvent;
import org.ccn.common.events.review.ReviewDeletedEvent;
import org.ccn.common.events.review.ReviewUpdatedEvent;

import java.time.LocalDate;

@Aggregate
@NoArgsConstructor
@Slf4j
public class ReviewAggregate {

    @AggregateIdentifier
    private String id;
    private String conferenceId;
    private LocalDate date;
    private String text;
    private Integer stars;

    @CommandHandler
    public ReviewAggregate(CreateReviewCommand command) {
        log.info("Handling CreateReviewCommand: {}", command.getId());

        // Validation
        if (command.getStars() < 1 || command.getStars() > 5) {
            throw new IllegalArgumentException("Stars must be between 1 and 5");
        }

        AggregateLifecycle.apply(ReviewCreatedEvent.builder()
                .id(command.getId())
                .conferenceId(command.getConferenceId())
                .date(command.getDate() != null ? command.getDate() : LocalDate.now())
                .text(command.getText())
                .stars(command.getStars())
                .build());
    }

    @CommandHandler
    public void handle(UpdateReviewCommand command) {
        log.info("Handling UpdateReviewCommand: {}", command.getId());

        if (command.getStars() < 1 || command.getStars() > 5) {
            throw new IllegalArgumentException("Stars must be between 1 and 5");
        }

        AggregateLifecycle.apply(ReviewUpdatedEvent.builder()
                .id(command.getId())
                .conferenceId(command.getConferenceId())
                .date(command.getDate())
                .text(command.getText())
                .stars(command.getStars())
                .build());
    }

    @CommandHandler
    public void handle(DeleteReviewCommand command) {
        log.info("Handling DeleteReviewCommand: {}", command.getId());
        AggregateLifecycle.apply(ReviewDeletedEvent.builder()
                .id(command.getId())
                .conferenceId(this.conferenceId)
                .build());
    }

    @EventSourcingHandler
    public void on(ReviewCreatedEvent event) {
        this.id = event.getId();
        this.conferenceId = event.getConferenceId();
        this.date = event.getDate();
        this.text = event.getText();
        this.stars = event.getStars();
    }

    @EventSourcingHandler
    public void on(ReviewUpdatedEvent event) {
        this.date = event.getDate();
        this.text = event.getText();
        this.stars = event.getStars();
    }

    @EventSourcingHandler
    public void on(ReviewDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }
}

