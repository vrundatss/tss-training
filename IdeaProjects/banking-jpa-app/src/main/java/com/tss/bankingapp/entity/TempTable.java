package com.tss.bankingapp.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Type;

@Entity
@Table(name = "temp_table")
public class TempTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long agencyId;

    @Enumerated(EnumType.STRING)
    private WebHook webHook;

    @Column(name = "case_type_ids")
    private Long[] caseTypeIds;
}