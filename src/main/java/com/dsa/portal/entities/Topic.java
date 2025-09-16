package com.dsa.portal.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "tbl_topic")
public class Topic {

    private Integer id;

    private String name;

    @ManyToOne
    private SubSection subSection;

    private LocalDate createdAt;

    private LocalDate updatedAt;
}
