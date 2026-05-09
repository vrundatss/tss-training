package com.tss.advancemapping_app.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseResponseDto {
    private Long courseId;
    private String courseName;
    private Integer duration;
    private Double fees;
    private Long instructorId;
}
