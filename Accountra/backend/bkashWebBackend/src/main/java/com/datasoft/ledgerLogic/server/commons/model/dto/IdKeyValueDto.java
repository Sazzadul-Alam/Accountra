package com.datasoft.ledgerLogic.server.commons.model.dto;

import lombok.Data;

@Data
public class IdKeyValueDto {
    private Integer key;
    private Integer value;
    public IdKeyValueDto() {}
    public IdKeyValueDto(Integer key, Integer value) {
        this.key = key;
        this.value = value;
    }
}
