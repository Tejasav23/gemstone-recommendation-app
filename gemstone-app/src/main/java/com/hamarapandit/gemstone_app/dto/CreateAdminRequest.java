package com.hamarapandit.gemstone_app.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAdminRequest {

    private String username;
    private String password;
}
