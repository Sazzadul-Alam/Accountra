package com.datasoft.ledgerLogic.server.commons.utils;


import java.util.*;

import static com.datasoft.ledgerLogic.server.commons.model.Strings.*;


public class DatabaseUtils {

    public static final String TABLE_SBU = "conf_sbu";
    public static final String TABLE_ORGANIZATION = "conf_organization";
    public static final String TABLE_PRODUCT = "conf_product";
    public static final String TABLE_RESOURCE = "conf_resource";
    public static final String TABLE_BANK_ACCOUNTS = "conf_bank";
    public static final String TABLE_COST_HEAD = "conf_cost_head";
    public static final String TABLE_BANK_STATEMENT = "bank_statement";
    public static final String SP_GET_LIST = "sp_get_list";
    public static final String sp_get_config = "sp_get_config";

    public static List<HashMap<String, String>> columnMappings(String tableName){
        switch (tableName) {
            case TABLE_SBU: return Arrays.asList(
                createMapping("SBU Name", "sbu_name", "string", "required"),
                createMapping("SBU Director", "sbu_director", "string", "required"),
                createMapping("Category", "category", "string", "required")
            );
            case TABLE_PRODUCT: return Arrays.asList(
                createMapping("SBU Name", "sub_name", "string", "required"),
                createMapping("Product/ Project Name", "project_name", "string", "required"),
                createMapping("Short Name", "short_name", "string", "required"),
                createMapping("Project Manager", "project_manager", "string", "required"),
                createMapping("Category", "category", "string", "required")
            );
            case TABLE_ORGANIZATION: return Arrays.asList(
                createMapping("Organization Name", "organization_name", "string", "required"),
                createMapping("Short Name", "short_name", "string", "required"),
                createMapping("Product Category", "product_category", "string", "required")
            );
            case TABLE_RESOURCE: return Arrays.asList(
                createMapping("SBU Name", "sbu_name", "string", "required"),
                createMapping("Product Name", "product_name", "string", "required"),
                createMapping("Current Resource", "current_resource", "string", "required"),
                createMapping("Salary", "salary", "double", "required")
            );
            case TABLE_COST_HEAD: return Arrays.asList(
                createMapping("Cost Head", "cost_head", "string", "required"),
                createMapping("SBU Name", "sbu_name", "string", "required"),
                createMapping("Product Name", "product_name", "string", "required"),
                createMapping("SBU Director", "sbu_director", "string", "required")
            );
            case TABLE_BANK_ACCOUNTS: return Arrays.asList(
                createMapping("A/C Name", "AC_Name", "string", "required"),
                createMapping("A/C No.", "AC_No", "string", "required"),
                createMapping("Bank Name", "bank_name", "string", "required"),
                createMapping("Branch Name", "branch_name", "string", "required"),
                createMapping("Routing No.", "routing_No", "string", "required"),
                createMapping("Swift Code", "swift_code", "string", "required")
            );
            case TABLE_BANK_STATEMENT: return Arrays.asList(
                createMapping("Tran Date", "tran_date", "date", "required"),
                createMapping("Tran Type", "tran_type", "string", "required"),
                createMapping("Reference No", "reference_no", "string", "required"),
                createMapping("Value Date", "value_date", "date", "required"),
                createMapping("Debit", "debit", "double", "required"),
                createMapping("Credit", "credit", "double", "required")
            );
            default: return new ArrayList<>();
        }
    }

    private static HashMap<String, String> createMapping(String excelKey, String dbKey, String dataType, String isRequired) {
        return new HashMap<String, String>(){{
            put(KEY_EXCEL, excelKey);
            put(KEY_DB, dbKey);
            put(KEY_DATATYPE, dataType);
            put("isRequired", isRequired);
        }};
    }

    public static String getTableName(String source) {
        switch (source) {
            case "sbu": return TABLE_SBU;
            case "product": return TABLE_PRODUCT;
            case "organization": return TABLE_ORGANIZATION;

            case "cost-head": return TABLE_COST_HEAD;
            case "resource": return TABLE_RESOURCE;

            case "bank": return TABLE_BANK_ACCOUNTS;
            case "statement": return TABLE_BANK_STATEMENT;
            default: return  "";
        }
    }
}
