package org.ccn.common.queries.review;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetReviewsByConferenceQuery {
    private String conferenceId;
}

