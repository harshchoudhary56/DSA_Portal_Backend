package com.dsa.portal.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "tbl_link_user_location")
public class LinkUserLocation {

    private Integer id;

    @OneToOne
    private User user;

    @OneToOne
    private Location location;
}
