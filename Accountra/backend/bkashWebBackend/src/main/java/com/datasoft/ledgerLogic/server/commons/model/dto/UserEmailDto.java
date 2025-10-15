package com.datasoft.ledgerLogic.server.commons.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserEmailDto {
    private String email;
    private String loginId;
    private String password;

    public UserEmailDto() {
    }

    public UserEmailDto(String email, String loginId, String password) {
        this.email = email;
        this.loginId = loginId;
        this.password = password;
    }
}
