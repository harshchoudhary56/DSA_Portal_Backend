package com.dsa.portal.response;

import lombok.Data;

@Data
public class UserResponse {

    private String firstName;

    private String lastName;

    private String email;

    private RoleResponse roleResponse;

    private LocationResponse locationResponse;
}
