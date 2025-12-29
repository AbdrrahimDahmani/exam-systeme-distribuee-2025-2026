package org.ccn.common.commands.review;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateReviewCommand {
    @TargetAggregateIdentifier
    private String id;
    private String conferenceId;
    private LocalDate date;
    private String text;
    private Integer stars;
}

