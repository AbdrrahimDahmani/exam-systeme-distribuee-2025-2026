package org.ccn.conference.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.ccn.common.events.review.ReviewCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public static final String REVIEW_EVENTS_TOPIC = "review-events";

    public void sendReviewEvent(ReviewCreatedEvent event) {
        try {
            String message = objectMapper.writeValueAsString(event);
            kafkaTemplate.send(REVIEW_EVENTS_TOPIC, event.getConferenceId(), message);
            log.info("Sent review event to Kafka: {}", event.getId());
        } catch (JsonProcessingException e) {
            log.error("Error serializing review event", e);
        }
    }
}

