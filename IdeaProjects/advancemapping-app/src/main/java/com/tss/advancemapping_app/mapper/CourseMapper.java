package com.tss.advancemapping_app.mapper;

import com.tss.advancemapping_app.DTO.request.CourseRequestDto;
import com.tss.advancemapping_app.DTO.response.CourseResponseDto;
import com.tss.advancemapping_app.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.*;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(source = "instructor.instructorId", target = "instructorId")
    CourseResponseDto toResponseDto(Course course);

    List<CourseResponseDto> toResponseDtoList(List<Course> courses);

    Course toEntity(CourseRequestDto dto);
}