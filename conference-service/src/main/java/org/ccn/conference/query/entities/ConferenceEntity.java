package org.ccn.conference.query.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.ccn.common.enums.ConferenceType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "conferences")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConferenceEntity {

    @Id
    private String id;

    private String title;

    @Enumerated(EnumType.STRING)
    private ConferenceType type;

    private LocalDate date;

    private Integer duration;

    private Integer registeredCount;

    private Double score;

    @OneToMany(mappedBy = "conference", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ReviewEntity> reviews = new ArrayList<>();
}
