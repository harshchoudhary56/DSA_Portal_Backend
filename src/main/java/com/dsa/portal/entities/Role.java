package com.dsa.portal.entities;

import com.dsa.portal.constants.RoleType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "tbl_role")
public class Role {

    private Integer id;

    @Enumerated(EnumType.STRING)
    private RoleType roleType;

}
