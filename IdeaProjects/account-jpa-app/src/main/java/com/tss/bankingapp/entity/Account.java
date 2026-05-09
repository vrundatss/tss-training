package com.tss.bankingapp.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Check;

import java.time.LocalDate;

@Entity
@Table(name = "accounts",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_account_number", columnNames = "account_number"),
                @UniqueConstraint(name = "uk_email", columnNames = "email"),
                @UniqueConstraint(name = "uk_mobile_no", columnNames = "mobile_no")
        })
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Check(constraints = "balance >= 0")
@SequenceGenerator(name = "custom_sequence", sequenceName = "MY_CUSTOM_SEQ", initialValue = 100, allocationSize = 1)
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "custom_sequence")
    private Integer accountId;

    @Column(name = "account_number", nullable = false, unique = true)
    private Long accountNumber;

    @Column(name = "holder_name", nullable = false)
    private String holderName;

    @Column(nullable = false)
    private Double balance;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "mobile_no", nullable = false, unique = true)
    private Long mobileNo;

    @Column(name = "creation_date", nullable = false)
    private LocalDate creationDate;

//    public void setAccountNumber(Long accountNumber) {
//        this.accountNumber = accountNumber;
//    }
//
//    public void setCreationDate(LocalDate creationDate) {
//        this.creationDate = creationDate;
//    }
}