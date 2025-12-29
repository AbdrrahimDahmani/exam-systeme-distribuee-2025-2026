package org.ccn.common.queries.conference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetConferenceQuery implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
}

