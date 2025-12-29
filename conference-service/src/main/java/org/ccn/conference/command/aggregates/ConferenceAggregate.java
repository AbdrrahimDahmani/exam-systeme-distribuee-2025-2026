package org.ccn.conference.command.aggregates;

import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.ccn.common.commands.conference.CreateConferenceCommand;
import org.ccn.common.commands.conference.DeleteConferenceCommand;
import org.ccn.common.commands.conference.UpdateConferenceCommand;
import org.ccn.common.enums.ConferenceType;
import org.ccn.common.events.conference.ConferenceCreatedEvent;
import org.ccn.common.events.conference.ConferenceDeletedEvent;
import org.ccn.common.events.conference.ConferenceUpdatedEvent;

import java.time.LocalDate;

@Aggregate
@NoArgsConstructor
@Slf4j
public class ConferenceAggregate {

    @AggregateIdentifier
    private String id;
    private String title;
    private ConferenceType type;
    private LocalDate date;
    private Integer duration;
    private Integer registeredCount;
    private Double score;

    @CommandHandler
    public ConferenceAggregate(CreateConferenceCommand command) {
        log.info("Handling CreateConferenceCommand: {}", command.getId());
        AggregateLifecycle.apply(ConferenceCreatedEvent.builder()
                .id(command.getId())
                .title(command.getTitle())
                .type(command.getType())
                .date(command.getDate())
                .duration(command.getDuration())
                .registeredCount(command.getRegisteredCount())
                .score(command.getScore())
                .build());
    }

    @CommandHandler
    public void handle(UpdateConferenceCommand command) {
        log.info("Handling UpdateConferenceCommand: {}", command.getId());
        AggregateLifecycle.apply(ConferenceUpdatedEvent.builder()
                .id(command.getId())
                .title(command.getTitle())
                .type(command.getType())
                .date(command.getDate())
                .duration(command.getDuration())
                .registeredCount(command.getRegisteredCount())
                .score(command.getScore())
                .build());
    }

    @CommandHandler
    public void handle(DeleteConferenceCommand command) {
        log.info("Handling DeleteConferenceCommand: {}", command.getId());
        AggregateLifecycle.apply(ConferenceDeletedEvent.builder()
                .id(command.getId())
                .build());
    }

    @EventSourcingHandler
    public void on(ConferenceCreatedEvent event) {
        this.id = event.getId();
        this.title = event.getTitle();
        this.type = event.getType();
        this.date = event.getDate();
        this.duration = event.getDuration();
        this.registeredCount = event.getRegisteredCount();
        this.score = event.getScore();
    }

    @EventSourcingHandler
    public void on(ConferenceUpdatedEvent event) {
        this.title = event.getTitle();
        this.type = event.getType();
        this.date = event.getDate();
        this.duration = event.getDuration();
        this.registeredCount = event.getRegisteredCount();
        this.score = event.getScore();
    }

    @EventSourcingHandler
    public void on(ConferenceDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }
}

