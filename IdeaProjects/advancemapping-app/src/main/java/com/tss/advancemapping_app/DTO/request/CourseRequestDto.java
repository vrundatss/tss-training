package com.tss.advancemapping_app.DTO.request;

import jakarta.persistence.Column;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CourseRequestDto {
    @Column
    @NonNull
    private String courseName;
    @NonNull
    @Column
    private Integer duration;
    @NonNull
    @Column
    private Double fees;

}
