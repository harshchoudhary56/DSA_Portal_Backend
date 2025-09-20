package com.dsa.portal.request;

import lombok.Data;

@Data
public class UserRequest {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Integer locationId;
    private Integer roleId;
}
