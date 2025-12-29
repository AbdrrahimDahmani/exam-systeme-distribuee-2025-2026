package org.ccn.conference.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryHandler;
import org.ccn.common.dto.ReviewDTO;
import org.ccn.common.queries.review.GetReviewQuery;
import org.ccn.common.queries.review.GetReviewsByConferenceQuery;
import org.ccn.conference.query.entities.ReviewEntity;
import org.ccn.conference.query.repositories.ReviewRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ReviewQueryHandler {

    private final ReviewRepository reviewRepository;

    @QueryHandler
    public ReviewDTO handle(GetReviewQuery query) {
        log.info("Handling GetReviewQuery: {}", query.getId());

        return reviewRepository.findById(query.getId())
                .map(this::toDTO)
                .orElse(null);
    }

    @QueryHandler
    public ReviewDTO[] handle(GetReviewsByConferenceQuery query) {
        log.info("Handling GetReviewsByConferenceQuery: {}", query.getConferenceId());

        return reviewRepository.findByConferenceId(query.getConferenceId()).stream()
                .map(this::toDTO)
                .toArray(ReviewDTO[]::new);
    }

    private ReviewDTO toDTO(ReviewEntity entity) {
        return ReviewDTO.builder()
                .id(entity.getId())
                .conferenceId(entity.getConference() != null ? entity.getConference().getId() : null)
                .date(entity.getDate())
                .text(entity.getText())
                .stars(entity.getStars())
                .build();
    }
}
