package org.ccn.conference.query.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.ccn.common.dto.ReviewDTO;
import org.ccn.common.queries.review.GetReviewQuery;
import org.ccn.common.queries.review.GetReviewsByConferenceQuery;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@Slf4j
public class ReviewQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<ReviewDTO>> getReview(@PathVariable String id) {
        log.info("Getting review by id: {}", id);
        return queryGateway.query(
                new GetReviewQuery(id),
                ResponseTypes.instanceOf(ReviewDTO.class)
        ).thenApply(review -> {
            if (review != null) {
                return ResponseEntity.ok(review);
            }
            return ResponseEntity.notFound().build();
        });
    }

    @GetMapping("/conference/{conferenceId}")
    public CompletableFuture<List<ReviewDTO>> getReviewsByConference(@PathVariable String conferenceId) {
        log.info("Getting reviews for conference: {}", conferenceId);
        return queryGateway.query(
                new GetReviewsByConferenceQuery(conferenceId),
                ResponseTypes.multipleInstancesOf(ReviewDTO.class)
        );
    }
}

