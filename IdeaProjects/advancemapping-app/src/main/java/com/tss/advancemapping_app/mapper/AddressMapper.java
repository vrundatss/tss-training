package com.tss.advancemapping_app.mapper;

import com.tss.advancemapping_app.DTO.request.AddressRequestDto;
import com.tss.advancemapping_app.DTO.response.AddressResponseDto;
import com.tss.advancemapping_app.entity.Address;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.*;

@Mapper(componentModel = "spring")
public interface AddressMapper {
    Address toEntity(AddressRequestDto dto);

    AddressResponseDto toResponseDto(Address address);

    List<AddressResponseDto> toResponseDtoList(List<Address> addresses);

    void updateAddressFromDto(AddressRequestDto dto , @MappingTarget Address address);
}
