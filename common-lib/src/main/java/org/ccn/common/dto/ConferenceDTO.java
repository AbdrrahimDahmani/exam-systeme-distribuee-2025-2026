package org.ccn.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.ccn.common.enums.ConferenceType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.io.Serializable;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConferenceDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Conference type is required")
    private ConferenceType type;

    @NotNull(message = "Date is required")
    private LocalDate date;

    @Positive(message = "Duration must be positive")
    private Integer duration;

    private Integer registeredCount;

    private Double score;
}

