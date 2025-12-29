package org.ccn.common.commands.keynote;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateKeynoteCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private String firstName;
    private String email;
    private String function;
}

