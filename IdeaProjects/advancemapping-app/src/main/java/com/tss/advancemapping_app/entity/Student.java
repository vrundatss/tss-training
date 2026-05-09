package com.tss.advancemapping_app.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.UniqueElements;
import java.util.List;

@SequenceGenerator(name = "custom_sequence", sequenceName = "MY_CUSTOM_SEQ", initialValue = 100, allocationSize = 1)
@Entity
@Table(name = "student",
        uniqueConstraints = {
        @UniqueConstraint(columnNames = "roll_no")
        })
@RequiredArgsConstructor
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE , generator =  "custom_sequence")
    private Long studentId;
    @Column(unique = true)
    private Long rollNo;
    @Column
    private String name;

//    @OneToOne(cascade = {CascadeType.MERGE , CascadeType.REMOVE , CascadeType.PERSIST})
    @OneToOne(cascade = CascadeType.ALL , fetch =  FetchType.LAZY)
    @JoinColumn(name = "address_id")
    private Address address;

    @ManyToMany
    @JoinTable(name = "student_course",
    joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses;
}