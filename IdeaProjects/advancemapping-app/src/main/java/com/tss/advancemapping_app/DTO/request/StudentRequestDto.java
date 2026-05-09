package com.tss.advancemapping_app.DTO.request;

import jakarta.validation.Valid;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.hibernate.validator.constraints.UniqueElements;

@Data
@NoArgsConstructor
public class StudentRequestDto {

    @NonNull
    private Long rollNo;

    @NonNull
    private String name;

    @Valid
    @NonNull
    private AddressRequestDto address;
}
