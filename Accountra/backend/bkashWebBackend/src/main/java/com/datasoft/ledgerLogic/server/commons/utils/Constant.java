package com.datasoft.ledgerLogic.server.commons.utils;

import java.util.Arrays;
import java.util.List;

public class Constant {
    public static final String DUPLICATE_KEY_MESSAGE = "The name '%s' that you have entered already exist!";
    public static final List<String> EXCEL_SUPPORTED_MIME_TYPES = Arrays.asList("application/vnd.ms-excel", "application/msexcel", "application/x-msexcel", "application/x-ms-excel", "application/x-excel",
            "application/x-dos_ms_excel", "application/xls", "application/xlsx", "xlsx", "application/x-xls", "application/octet-stream", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    public static final String CSV_SUPPORTED_MIME_TYPE = "text/csv";
    public static final String SUCCESS = "success";
    public static final String FAIL = "fail";
    public static final String EXECUTION_FAIL = "Something went wrong";
    public static final String ASSESSMENT = "ASSESSMENT";
    public static final String EDOC = "EDOC";

    public static final List<String> VIDEO_SUPPORTED_MIME_TYPES = Arrays.asList( ".3gp", ".avi", ".mkv", ".mov", ".mp4", ".mpeg", ".ts", ".webm");
    public static final List<String> AUDIO_SUPPORTED_MIME_TYPES = Arrays.asList( ".m4a", ".mp3", ".mp4", ".ogg", ".wav");
    public static final List<String> DOCUMENT_SUPPORTED_MIME_TYPES = Arrays.asList( ".doc", ".docx", ".pdf", ".xlsx", ".txt", ".jpeg", ".png");

    public static final String BATCH_SCHEDULE_EVIDENCE = "BATCH_SCHEDULE_EVIDENCE";
    /**
     * SP LIST
     *
     * @author Mahadi Hasan Joy
     * @Since 09-03-2021
     */
    public static final String THANA_LIST = "sp_get_thana_list";
    public static final String AREA_LIST = "sp_get_business_area_list";
    public static final String PLANNING_AGENT_LIST = "sp_get_agentlist";
    public static final String PLANNING_MERCHANT_LIST = "sp_get_merchantlist";
    public static final String PLANNING_DH_LIST = "sp_get_dhlist";
    public static final String PLANNING_DSO_LIST = "sp_get_dsolist";
    public static final String PLANNING_DAO_LIST = "sp_get_daolist";
    public static final String QRY_FILTER_KEY = "sp_qry_get_filter_key";
    public static final String QRY_FILTER_VALUE = "sp_qry_get_filter_value";
    public static final String PLAN_FCA_FILTER = "sp_qry_get_fca_plan_list";
    public static final String SP_GET_TRANSACTION_TYPE = "sp_qry_get_transaction_type";
    public static final String SP_GET_CPS_TRANSACTION_TYPE = "sp_qry_get_cps_transaction_type";
    public static final String SP_GET_MAPPED_TRANSACTION_TYPE = "sp_inv_get_mapping_transaction_type";
    public static final String SP_GET_MAPPING_TRANSACTION_TYPE = "sp_inv_upd_mapping_transaction_type";

    public static final String QUERY_LOG_SP = "sp_qry_get_query_log";
    public static final String QUERY_INITIAL_SP = "sp_qry_get_query_initial_data";
    public static final String RECOMMENDATION_DETAILS_SP = "sp_rec_get_recommendation_details";
    public static final String RECOMMENDATION_REASSIGN_LIST_SP = "sp_rec_implementation_reassign_list";
    public static final String QUERY_COMMON_SP = "sp_qry_get_list";
    public static final String QUERY_ENQUIRY_AGAINST = "sp_qry_get_enquiry_against";
    public static final String QUERY_GET_VIEW_LIST = "sp_qry_get_query_view";
    public static final String QUERY_DELETE_LIST = "sp_qry_del_query_log";
    public static final String QUERY_UPDATE_INVESTIGATION_STATUS = "sp_qry_upd_investigation_status";
    public static final String QUERY_UPDATE_APPROVAL_STATUS = "sp_apr_upd_approval_status";
    public static final String QUERY_GET_EMAIL_SET = "sp_qry_get_email_set";
    public static final String QUERY_USER_TEAM_INFO = "sp_get_user_team_info";
    public static final String GET_ALL_NOTIFICATION = "sp_qry_get_notification";
    public static final String GET_GENERATE_NOTIFICATION = "sp_generate_notification";
    public static final String QUERY_ENQUIRY_AGAINST_HISTORY_CHECK = "sp_qry_get_enquiry_hostory_check";
    public static final String QUERY_ENQUIRY_AGAINST_FILE_UPLOAD = "sp_qry_enquiry_against_file_upload";
    public static final String QUERY_HISTORY_CHECK_REMARK_ADD = "sp_qry_ins_history_check_remark";
    public static final String VICTIM_FRAUDER_LIST = "sp_qry_get_victim_fraudster_list";
    public static final String INVESTIGARION_VIEW_LIST = "sp_qry_get_investigation_request";
    public static final String INVESTIGARION_GET_REQ = "sp_qry_get_ongoing_investigation";
    public static final String INVESTIGARION_MONITOR_LIST = "sp_qry_get_monitor_investigation";
    public static final String ASSIGNED_INVESTIGATION_LIST = "sp_qry_get_assigned_investigation";
    public static final String INVESTIGARION_OFFICER_LIST = "sp_qry_get_investigation_officer";
    public static final String EA_INVESTIGARION_OFFICER_LIST = "sp_qry_get_investigation_ea_officer";
    public static final String REASSIGN_CAO_LIST = "sp_qry_get_reassign_cao_list";
    public static final String APPROVAL_MEMO_ISSUER_LIST = "sp_apr_get_approvel_memo_issuer";
    public static final String INVESTIGARION_WRITE_REPORT_LIST = "sp_inv_get_report_writing_list";
    public static final String INVESTIGARION_TRANSACTION_ANALYSIS = "sp_inv_get_transaction_analysis";
    public static final String TRANSACTION_ANALYSIS_GET_ALL_TRNX = "sp_inv_get_all_trnx_type_transaction_analysis";
    //    public static final String  INVESTIGARION_TRANSACTION_ANALYSIS= "sp_inv_get_transaction_analysis_0616";
    public static final String INVESTIGARION_DETAIL_IRM = "sp_inv_get_investigation_details_irm";
    public static final String INVESTIGARION_DETAIL_FILTER_KEY = "sp_inv_get_investigation_details_filter_key";
    public static final String INVESTIGARION_DETAIL_FILTER_VALUE = "sp_inv_get_investigation_details_filter_value";
    public static final String APPROVAL_GET_QUERY_LIST = "sp_apr_get_approval_list";
    public static final String INVESTIGARION_DETAILS_VIEW = "sp_inv_get_investigation_details_view";
    //    public static final String  APPROVAL_GET_QUERY_LIST= "sp_apr_get_query_approval";
    public static final String APPROVAL_MEMO_DETAILS = "sp_apr_get_approval_memo";
    public static final String APPROVAL_MEMO_List = "sp_apr_get_approval_memo_list";
    public static final String DELETE_MEMO = "sp_apr_del_approval_memo";
    public static final String INVESTIGATION_CHECK_INVOLVEMENT = "sp_inv_get_assigned_check";
    public static final String INV_INS_REC = "sp_inv_ins_recommendation";
    public static final String RECOMMENDATION_LIST = "sp_inv_get_recommendation_list";
    public static final String UPDATE_RECOMMENDATION = "sp_inv_upd_recommendation";
    public static final String HISTORY_DATA_UPLOAD_REPORT = "sp_qry_history_upload_check";
    public static final String TEAK_CHECK = "sp_qry_team_check";
    public static final String REPORT_LIST = "sp_qry_report_list";
    public static final String REPORT_DATA = "sp_qry_gen_all_report";
    public static final String REVERTED_IRM_LIST = "sp_qry_reverted_irm_list";
    public static final String SP_UNLOCK_RECORD = "sp_kill_txn_thread_id";
    public static final String ACCOUNT_QUERY = "sp_get_account_query";
    public static final String ACCOUNT_QUERY_MONITOR_LIST = "sp_qry_get_account_qry_monitor_list";
    public static final String ACCOUNT_QUERY_Enquiry_HISTORY_LIST = "sp_qry_get_account_qry_enquiry_list";
    public static final String ACCOUNT_QUERY_PDF_DATA = "sp_qry_get_account_qry_pdf_data";
    public static final String CONTROL_REPORT_LIST = "sp_cr_get_list";
    public static final String GET_RECORD_LOCK_LIST = "sp_get_record_lock_list";
    public static final String CONTROL_REPORT_QUESTIONNAIRE_LIST = "sp_cr_question_list";
    public static final String MONTHLY_PlAN_LIST = "sp_get_fca_plan_datecard";
    public static final String APPROVAL_MEMO_TYPE_LIST = "sp_get_approval_memo_type";

    public static final String REGION_NOT_FOUND = "Region not selected for particular user";
    public static final String DSO_ACCOUNT_NOT_FOUND = "DSO Account Number not found";

    public static final String DH_ACCOUNT_NOT_FOUND = "DH Account Number not found";
    public static final String ASSESSEE_NOT_FOUND = "Assessee not found";
    public static final String DISTRICT_NOT_FOUND = "District not selected for particular user";
    public static final String THANA_NOT_FOUND = "Thana not selected for particular user";

    // Unsuccessful / Duplicate Type
    public static final String SAVE_UNSUCCESSFUL = "Save Unsuccessful";

    // Formatting Type
    public static final String DATE_FORMAT = "yyyy-MM-dd";


    // SQL Tokens
    public static final String AND = " AND ";
    public static final String LIKE = " LIKE ";
    public static final String OR = " OR ";

    public static final String EDD_REQUEST = "EDD REQUEST";
    public static final String SAVE = "SAVE";
    public static final String PUBLISHED = "PUBLISHED";
    public static final String COMPLETED = "Closed";
    public static final String DRAFT = "Draft";
    public static final String SUBMITTED = "Submitted";
    public static final String REVERTED = "Reverted";
    public static final String SUBMIT = "SUBMIT";
    public static final String ASSESSED = "ASSESSED";
    public static final String PLANNED = "PLANNED";
    public static final String CONTROL_REPORT = "Control Report";


    public static final String ACCCOUNT_INFO = "sp_edd_get_account_info";
    public static final String INV_EDD_REQUEST_LIST = "sp_inv_edd_request_list";
    public static final String INV_EDD_GET_DETAILS = "sp_edd_get_details";
    public static final String EDD_REASSIGNED = "sp_edd_reassigned";
    public static final String SP_GET_EDD_ID_BY_APR_ID = "sp_edd_reassigned";
    public static final String EDD_PARK = "sp_inv_edd_record_park";
    public static final String REC_EDD_PARK = "sp_recom_edd_record_park";
    public static final String SP_ASSESSMENT_SUBMIT_VALIDATE = "sp_edd_val_b4Submit";
    public static final String SP_EDD_MONITOR_LIST = "sp_inv_edd_request_list";
    public static final String SP_UPD_EDD_AFTR_ASSESSED = "sp_upd_edd_question_aft_assessed";
    public static final String INV_COMMON_LIST = "'INVESTIGATION', 'INV RECOMMENDATION', 'INV APPROVAL'";
    public static final String APR_COMMON_LIST = "'APPROVAL MEMO', 'AM APPROVAL'";
    public static final String INVESTIGATION = "Investigation";
    public static final String INV_RECOMMENDATION = "INV RECOMMENDATION";
    public static final String INV_APPROVAL = "INV APPROVAL";
    public static final String APPROVAL_MEMO = "APPROVAL MEMO";
    public static final String AM_APPROVAL = "AM APPROVAL";
}
