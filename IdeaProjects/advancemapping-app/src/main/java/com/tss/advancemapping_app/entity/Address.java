package com.tss.advancemapping_app.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@RequiredArgsConstructor
@Data
@Table(name = "address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long addressId;

    private String city;
    private String state;
    private Integer pincode;

    // for bidirectional...to perform student operations through student....
    @OneToOne(mappedBy = "address")
    private Student student;
}
