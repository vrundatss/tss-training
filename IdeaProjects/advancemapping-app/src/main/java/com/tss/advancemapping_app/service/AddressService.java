package com.tss.advancemapping_app.service;

import com.tss.advancemapping_app.DTO.request.AddressRequestDto;
import com.tss.advancemapping_app.DTO.response.AddressResponseDto;

public interface AddressService {
    AddressResponseDto updateAddress(Long addressId, AddressRequestDto addressRequestDto);

    AddressResponseDto addressByStudentRollNo(Long rollNo);
}
