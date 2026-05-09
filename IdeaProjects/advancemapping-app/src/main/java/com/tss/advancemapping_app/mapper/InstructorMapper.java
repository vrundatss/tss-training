package com.tss.advancemapping_app.mapper;

import com.tss.advancemapping_app.DTO.request.InstructorRequestDto;
import com.tss.advancemapping_app.DTO.response.InstructorResponseDto;
import com.tss.advancemapping_app.entity.Instructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import java.util.*;


@Mapper(componentModel = "spring", uses = CourseMapper.class)
public interface InstructorMapper {
    Instructor toEntity(InstructorRequestDto dto);

    InstructorResponseDto toResponseDto(Instructor instructor);

    List<InstructorResponseDto> toResponseDtoList(List<Instructor> instructors);
}
