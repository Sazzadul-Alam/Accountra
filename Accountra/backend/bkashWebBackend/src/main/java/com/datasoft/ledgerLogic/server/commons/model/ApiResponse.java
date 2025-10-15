package com.datasoft.ledgerLogic.server.commons.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiResponse {
    private Integer statusCode;
    private String message;
    private Object result;
    private Integer total;
    private Boolean permission;

    public ApiResponse(Integer statusCode, String message, Object result) {
        this.statusCode = statusCode;
        this.message = message;
        this.result = result;
    }

    public ApiResponse(Integer statusCode, String message, Object result, Integer total,Boolean permission) {
        this.statusCode = statusCode;
        this.message = message;
        this.result = result;
        this.total = total;
        this.permission = permission;
    }
}
