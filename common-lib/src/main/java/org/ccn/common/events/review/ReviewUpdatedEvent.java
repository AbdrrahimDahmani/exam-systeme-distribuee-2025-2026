package org.ccn.common.events.review;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewUpdatedEvent {
    private String id;
    private String conferenceId;
    private LocalDate date;
    private String text;
    private Integer stars;
}

