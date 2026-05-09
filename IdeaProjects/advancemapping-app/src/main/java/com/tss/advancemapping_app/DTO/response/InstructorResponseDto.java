package com.tss.advancemapping_app.DTO.response;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class InstructorResponseDto {
    private Long instructorId;
    private String name;
    private String qualification;
}
