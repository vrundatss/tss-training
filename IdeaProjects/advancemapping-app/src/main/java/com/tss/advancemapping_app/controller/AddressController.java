package com.tss.advancemapping_app.controller;


import com.tss.advancemapping_app.DTO.request.AddressRequestDto;
import com.tss.advancemapping_app.DTO.response.AddressResponseDto;
import com.tss.advancemapping_app.DTO.response.StudentResponseDto;
import com.tss.advancemapping_app.exception.ResourceNotFoundException;
import com.tss.advancemapping_app.service.AddressService;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/studentapp")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PatchMapping("/addresses/{rollNo}")
    public ResponseEntity<AddressResponseDto> updateAddress(
            @Valid  @NonNull @PathVariable Long rollNo,
            @Valid @RequestBody AddressRequestDto dto) throws ResourceNotFoundException {

        return ResponseEntity.ok(addressService.updateAddress(rollNo, dto));
    }


}
