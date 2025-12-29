package org.ccn.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewAnalyticsDTO {
    private String windowStart;
    private String windowEnd;
    private Long reviewCount;
    private Double totalStars;
    private Double averageStars;
}

