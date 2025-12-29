package org.ccn.keynote.command.aggregates;

import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.ccn.common.commands.keynote.CreateKeynoteCommand;
import org.ccn.common.commands.keynote.DeleteKeynoteCommand;
import org.ccn.common.commands.keynote.UpdateKeynoteCommand;
import org.ccn.common.events.keynote.KeynoteCreatedEvent;
import org.ccn.common.events.keynote.KeynoteDeletedEvent;
import org.ccn.common.events.keynote.KeynoteUpdatedEvent;

@Aggregate
@NoArgsConstructor
@Slf4j
public class KeynoteAggregate {

    @AggregateIdentifier
    private String id;
    private String name;
    private String firstName;
    private String email;
    private String function;

    @CommandHandler
    public KeynoteAggregate(CreateKeynoteCommand command) {
        log.info("Handling CreateKeynoteCommand: {}", command.getId());
        AggregateLifecycle.apply(KeynoteCreatedEvent.builder()
                .id(command.getId())
                .name(command.getName())
                .firstName(command.getFirstName())
                .email(command.getEmail())
                .function(command.getFunction())
                .build());
    }

    @CommandHandler
    public void handle(UpdateKeynoteCommand command) {
        log.info("Handling UpdateKeynoteCommand: {}", command.getId());
        AggregateLifecycle.apply(KeynoteUpdatedEvent.builder()
                .id(command.getId())
                .name(command.getName())
                .firstName(command.getFirstName())
                .email(command.getEmail())
                .function(command.getFunction())
                .build());
    }

    @CommandHandler
    public void handle(DeleteKeynoteCommand command) {
        log.info("Handling DeleteKeynoteCommand: {}", command.getId());
        AggregateLifecycle.apply(KeynoteDeletedEvent.builder()
                .id(command.getId())
                .build());
    }

    @EventSourcingHandler
    public void on(KeynoteCreatedEvent event) {
        this.id = event.getId();
        this.name = event.getName();
        this.firstName = event.getFirstName();
        this.email = event.getEmail();
        this.function = event.getFunction();
    }

    @EventSourcingHandler
    public void on(KeynoteUpdatedEvent event) {
        this.name = event.getName();
        this.firstName = event.getFirstName();
        this.email = event.getEmail();
        this.function = event.getFunction();
    }

    @EventSourcingHandler
    public void on(KeynoteDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }
}

