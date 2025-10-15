package com.datasoft.ledgerLogic.server.commons.model.enums;

public enum FilterKeyWords {
    WHERE(""),
    AND("AND"),
    OR("OR"),
    IS("="),
    IS_NOT("<>"),
    IS_BEFORE("<"),
    IS_AFTER(">"),
    IS_ON_OR_BEFORE("<="),
    IS_ON_OR_AFTER(">=");

    public final String label;

    public String getValue(){
        return this.label;
    }

    FilterKeyWords(String label) {
        this.label = label;
    }


}
