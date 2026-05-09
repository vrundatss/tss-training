package com.tss.advancemapping_app.DTO.request;

import jakarta.persistence.Column;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InstructorRequestDto {
    @Column
    @NonNull
    private String name;
    @Column
    @NonNull
    private String qualification;
}
