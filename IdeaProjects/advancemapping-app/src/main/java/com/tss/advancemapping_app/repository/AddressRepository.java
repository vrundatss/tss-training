package com.tss.advancemapping_app.repository;

import com.tss.advancemapping_app.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address , Long> {
}
