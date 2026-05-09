package com.tss.advancemapping_app.service;

import com.tss.advancemapping_app.DTO.request.AddressRequestDto;
import com.tss.advancemapping_app.DTO.response.AddressResponseDto;
import com.tss.advancemapping_app.DTO.response.StudentResponseDto;
import com.tss.advancemapping_app.entity.Address;
import com.tss.advancemapping_app.entity.Student;
import com.tss.advancemapping_app.exception.ResourceNotFoundException;
import com.tss.advancemapping_app.mapper.AddressMapper;
import com.tss.advancemapping_app.repository.AddressRepository;
import com.tss.advancemapping_app.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService{

    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;
    private final StudentRepository studentRepository;


    @Override
    public AddressResponseDto updateAddress(Long rollNo, AddressRequestDto addressRequestDto) throws ResourceNotFoundException{

        Student student = studentRepository.findByRollNo(rollNo);

        Address address = student.getAddress();

        if (address == null) {
            throw new ResourceNotFoundException("Address not found for student roll NO : ",rollNo);
//                address = addressMapper.toEntity(addressRequestDto);
//                student.setAddress(address);
        }

        addressMapper.updateAddressFromDto(addressRequestDto, address);

        addressRepository.save(address);
//        studentRepository.save(student);

        return addressMapper.toResponseDto(address);
    }

    @Override
    public AddressResponseDto addressByStudentRollNo(Long rollNo) throws ResourceNotFoundException{
        Student student = studentRepository.findByRollNo(rollNo);

        if(student == null){
            new ResourceNotFoundException("Student", rollNo);
        }

        Address address = student.getAddress();

        if (address == null) {
            throw new ResourceNotFoundException(
                    "Address not found for student Roll NO : ", rollNo
            );
        }

        return addressMapper.toResponseDto(address);
    }


}
