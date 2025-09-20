package com.dsa.portal.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tbl_link_user_location")
public class LinkUserLocation {

    private Integer id;

    @OneToOne
    private User user;

    @OneToOne
    private Location location;
}
