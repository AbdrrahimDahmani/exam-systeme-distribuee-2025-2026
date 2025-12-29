package org.ccn.common.events.keynote;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KeynoteCreatedEvent {
    private String id;
    private String name;
    private String firstName;
    private String email;
    private String function;
}

