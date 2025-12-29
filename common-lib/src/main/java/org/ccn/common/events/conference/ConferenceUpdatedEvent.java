package org.ccn.common.events.conference;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.ccn.common.enums.ConferenceType;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConferenceUpdatedEvent {
    private String id;
    private String title;
    private ConferenceType type;
    private LocalDate date;
    private Integer duration;
    private Integer registeredCount;
    private Double score;
}

