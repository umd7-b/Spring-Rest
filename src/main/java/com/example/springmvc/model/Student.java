package com.example.springmvc.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "student")
@Data
public class Student {

    @Id
    @Column(length = 50)
    private String id;

    @Column(nullable=false, length = 100)
    private String name;

    @Column(nullable=false, length = 100)
    private LocalDate dob;

    @Column(nullable= false,length = 50)
    private String department;

    @Column(nullable=false)
    private Integer approved;
}
