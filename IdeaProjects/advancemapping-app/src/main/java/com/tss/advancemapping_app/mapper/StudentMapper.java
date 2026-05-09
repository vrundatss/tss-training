package com.tss.advancemapping_app.mapper;

import com.tss.advancemapping_app.DTO.request.StudentRequestDto;
import com.tss.advancemapping_app.DTO.response.StudentResponseDto;
import com.tss.advancemapping_app.entity.Student;
import org.mapstruct.Mapper;
import java.util.*;

@Mapper(componentModel = "spring" )
public interface StudentMapper {
    Student toEntity(StudentRequestDto dto);

    StudentResponseDto toResponseDto(Student student);

    List<StudentResponseDto> toResponseDtoList(List<Student> students);
}
