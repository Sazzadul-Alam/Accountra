package com.datasoft.ledgerLogic.server.commons.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PagedResponse {
    private List<Map<String, Object>> content;
    private Integer totalData;


    public PagedResponse(Map<String, Object> totalData) {
    }
}
