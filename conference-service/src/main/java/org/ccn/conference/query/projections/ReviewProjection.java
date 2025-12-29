package org.ccn.conference.query.projections;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.ccn.common.events.review.ReviewCreatedEvent;
import org.ccn.common.events.review.ReviewDeletedEvent;
import org.ccn.common.events.review.ReviewUpdatedEvent;
import org.ccn.conference.query.entities.ReviewEntity;
import org.ccn.conference.query.repositories.ConferenceRepository;
import org.ccn.conference.query.repositories.ReviewRepository;
import org.ccn.conference.service.KafkaProducerService;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ReviewProjection {

    private final ReviewRepository reviewRepository;
    private final ConferenceRepository conferenceRepository;
    private final KafkaProducerService kafkaProducerService;

    @EventHandler
    public void on(ReviewCreatedEvent event) {
        log.info("Projecting ReviewCreatedEvent: {}", event.getId());

        conferenceRepository.findById(event.getConferenceId()).ifPresent(conference -> {
            ReviewEntity entity = ReviewEntity.builder()
                    .id(event.getId())
                    .date(event.getDate())
                    .text(event.getText())
                    .stars(event.getStars())
                    .conference(conference)
                    .build();

            reviewRepository.save(entity);

            // Update conference score
            updateConferenceScore(event.getConferenceId());

            // Send to Kafka for analytics
            kafkaProducerService.sendReviewEvent(event);
        });
    }

    @EventHandler
    public void on(ReviewUpdatedEvent event) {
        log.info("Projecting ReviewUpdatedEvent: {}", event.getId());

        reviewRepository.findById(event.getId()).ifPresent(entity -> {
            entity.setDate(event.getDate());
            entity.setText(event.getText());
            entity.setStars(event.getStars());
            reviewRepository.save(entity);

            updateConferenceScore(event.getConferenceId());
        });
    }

    @EventHandler
    public void on(ReviewDeletedEvent event) {
        log.info("Projecting ReviewDeletedEvent: {}", event.getId());
        reviewRepository.deleteById(event.getId());

        if (event.getConferenceId() != null) {
            updateConferenceScore(event.getConferenceId());
        }
    }

    private void updateConferenceScore(String conferenceId) {
        conferenceRepository.findById(conferenceId).ifPresent(conference -> {
            var reviews = reviewRepository.findByConferenceId(conferenceId);
            if (!reviews.isEmpty()) {
                double avgScore = reviews.stream()
                        .mapToInt(ReviewEntity::getStars)
                        .average()
                        .orElse(0.0);
                conference.setScore(avgScore);
                conferenceRepository.save(conference);
            }
        });
    }
}

