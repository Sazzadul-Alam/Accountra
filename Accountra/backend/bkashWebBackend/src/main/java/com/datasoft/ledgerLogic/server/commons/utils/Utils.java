package com.datasoft.ledgerLogic.server.commons.utils;

import com.datasoft.ledgerLogic.server.role.Role;
import com.datasoft.ledgerLogic.server.user.model.User;
import com.datasoft.ledgerLogic.server.commons.model.filter.FilterCriteria;
import com.datasoft.ledgerLogic.server.commons.model.ApiResponse;
import com.datasoft.ledgerLogic.server.user.service.UserService;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Component
@Slf4j
public class Utils {

    @Autowired
    private UserService userService;


    public static final long ONE_DAY_IN_MILLIS = 24 * 60 * 60 * 1000;
    private static final Short OFFSET_ONE_DAY = 1;
    private static final ZoneId DEFAULT_TIMEZONE_ID = ZoneId.systemDefault();
    private static AtomicLong uniqueIdentifier = new AtomicLong(new Date().getTime());

    public static Date getStartOfTheYear() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.set(Calendar.DAY_OF_YEAR, 1);
        return cal.getTime();
    }

    public static Date getEndOfTheYear() {

        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.set(Calendar.MONTH, 11);
        cal.set(Calendar.DAY_OF_MONTH, 31);
        return cal.getTime();
    }

    public static Date getFirstDayOfMonth(int month, int year) {
        LocalDate firstDayOfMonth = LocalDate.of(year, month, 1).withDayOfMonth(1);
        return Date.from(firstDayOfMonth.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public static Date getLastDayOfMonth(int month, int year) {
        LocalDate initial = LocalDate.of(year, month, 1);
        LocalDate lastDayOfMonth = initial.withDayOfMonth(initial.lengthOfMonth());
        return Date.from(lastDayOfMonth.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public static LocalDate convertDateToLocalDate(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public static Date getEndOfDay(LocalDate localDate) {
        LocalDateTime time = LocalDateTime.of(localDate, LocalTime.MAX);
        return Date.from(time.atZone(DEFAULT_TIMEZONE_ID).toInstant());
    }

    public static Date getStartOfDay(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay(DEFAULT_TIMEZONE_ID).toInstant());
    }

    public static Date getStartOfDayFromDate(Date date) {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            date = formatter.parse(formatter.format(date));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return date;
    }

    public static void writeInJson(Field field, Object value, JsonGenerator jgen, SerializerProvider provider) throws IOException, IllegalAccessException {
        field.setAccessible(true);
        provider.defaultSerializeField(field.getName(), field.get(value), jgen);
    }

    public static String getRandomAlphaNumeric() {
        // length is bounded by 256 Character
        byte[] array = new byte[256];
        new Random().nextBytes(array);
        String randomString = new String(array, StandardCharsets.UTF_8);
        StringBuilder r = new StringBuilder();
        int n = 8; //character length
        String alphaNumericString = randomString.replaceAll("[^A-Za-z0-9]", "");// remove all spacial char
        for (int k = 0; k < alphaNumericString.length(); k++) {
            if (Character.isLetter(alphaNumericString.charAt(k)) && (n > 0) || Character.isDigit(alphaNumericString.charAt(k)) && (n > 0)) {
                r.append(alphaNumericString.charAt(k));
                n--;
            }
        }
        return r.toString();
    }

    public static Integer getCurrentYear() {
        return LocalDate.now().getYear();
    }

    /**
     * Create a response object with arbitrary number of properties
     *
     * @param status  true or false to indicate success
     * @param objects always of length which is a multiple of 2, the first object in every pair is the key and should be string
     *                the second of the pair should be the object
     * @return the resultant response
     */
    public static Map<String, Object> toResponseAsMap(Boolean status, Object... objects) {
        Map<String, Object> map = new HashMap<>();
        assert objects.length % 2 == 0;
        map.put("status", status);
        for (int i = 0; i < objects.length; i += 2) {
            map.put((String) objects[i], objects[i + 1]);
        }
        return map;
    }

    public static String generateUniqueIdentifier() {
        return String.valueOf(uniqueIdentifier.incrementAndGet());
    }

    public static String transformString(String string) {
        return string.replaceAll("[-*^_\\s+]", "").toUpperCase();
    }

    public boolean hasPermission(String taskName) {
        User user = userService.getCurrentAuthenticatedUser();
        HashSet<String> taskSet = new HashSet<>();
        Set<Role> roles = user.getRoles();
        roles.forEach(role -> {
            role.getTasks().forEach(task -> {
                taskSet.add(task.getUrl());
            });
        });
        if (taskSet.contains(taskName)) {
            return true;
        } else {
            return false;
        }
    }

    public static String formatDateForReport(Date date) {
        if (date != null) {
            return new SimpleDateFormat("dd-MM-yyyy").format(date);
        }
        return "";
    }

    public static String formatTime24HrFormatForReport(Date date) {
        if (date != null) {
            return new SimpleDateFormat("HH:mm:ss").format(date);
        }
        return "";
    }

    public static String formatDateForUserLists(Date date) {
        return date != null ? new SimpleDateFormat("dd-MM-yyyy, HH:mm:ss a").format(date) : "";
    }


    public static void doManualAuthentication(String loginId, String password) {
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(loginId, password);
        SecurityContextHolder.getContext().setAuthentication(token);
        String securityLoginId = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("loginId:{}", securityLoginId);
    }

    // ----------------------------------- Training Module start-----------------------------------------------------

    public static Date stringToDate(String strDate) {
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            String arr[] = strDate.split("-");
            int intValue = Integer.parseInt(arr[0]);
            if (intValue >= 1970 && intValue <= 2037) {
                date = df.parse(strDate);
            }
        } catch (ParseException e) {
            System.err.println(e.getMessage());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return date;
    }

    public static Date stringToTime(String time) {
        SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss a");
        Date date = null;
        try {
            date = df.parse(time);
        } catch (ParseException e) {
            System.err.println(e.getMessage());
        }
        return date;
    }

    public static Date convertDateTime(Timestamp timestamp) {
        if (timestamp != null) {
            return new Date(timestamp.getTime());
        }
        return null;
    }

    public static Boolean getStatus() {
        return true;
    }

    public static Date getDate() {
        return new Date();
    }

    public static Page<Map<String, Object>> getPage(List<Map<String, Object>> list, Pageable pageable) {
        long totalRow = 0;
        if (!list.isEmpty()) {
            totalRow = Long.parseLong(String.valueOf(list.get(0).get("totalRow")));
        }
        return new PageImpl<>(list, pageable, totalRow);
    }

    public static ApiResponse getPageResponse(List<Map<String, Object>> list, Pageable pageable) {
        long totalRow = 0;
        if (!list.isEmpty()) {
            totalRow = Long.parseLong(String.valueOf((list.get(0).get("totalRow") == null) ? 0 : list.get(0).get("totalRow")));
        }
        return getApiResponseByPage(new PageImpl<>(list, pageable, totalRow));
    }

    public static ApiResponse formatAsPagedResponse(Map<String, Object> spResult, Pageable pageable) {
        return getApiResponseByPage(
                new PageImpl<>(
                        (List<Map<String, Object>>)spResult.get("#result-set-1"),
                        pageable,
                        ((spResult.containsKey("totalRow"))?(Number)spResult.get("totalRow"):(Number)spResult.get("totalrow")).longValue()));
//                        ((Number)spResult.get("totalRow")).longValue() ) );
    }

    public static ApiResponse getPageResponseWithPermission(List<Map<String, Object>> list, Pageable pageable, Integer totalRow, Boolean permission) {
        return getApiResponseByPageWithPermission(new PageImpl<>(list, pageable, totalRow), permission);
    }

    public static ApiResponse getApiResponseByPage(Page<?> list) {
        if (!list.getContent().isEmpty()) {
            return new ApiResponse(HttpStatus.OK.value(), "data fetch successfully", list);
        }
        return new ApiResponse(HttpStatus.NO_CONTENT.value(), "No Results found", list);
    }

    public static ApiResponse getApiResponseByPageWithPermission(Page<?> list, Boolean permission) {
        if (!list.getContent().isEmpty()) {
            return new ApiResponse(HttpStatus.OK.value(), "data fetch successfully", list, list.getSize(), permission);
        }
        return new ApiResponse(HttpStatus.NO_CONTENT.value(), "No Results found", list, 0, permission);
    }

    public static ApiResponse getApiResponse(List<Map<String, Object>> list) {
        if (list != null && !list.isEmpty()) {
            generateLog(Constant.SUCCESS, "total " + list.size() + " row fetch successfully");
            return new ApiResponse(HttpStatus.OK.value(), "data fetch successfully", list);
        }
        generateLog(Constant.FAIL, "No Data Found");
        return new ApiResponse(HttpStatus.NO_CONTENT.value(), "No Results found", new ArrayList<>());
    }

    public static ApiResponse prepareCommonListResponse(ArrayList<?> data) {
        if (data == null) {
            return new ApiResponse(HttpStatus.NO_CONTENT.value(), "No Data Found", null);
        }
        if (data.size() == 1) {
            String firstString = data.get(0).toString();
            String[] array = firstString.split("=");
            if (array.length > 0 && array[1].replace("}", "").equals("null")) {
                String value = firstString.split("=")[1].replace("}", "");
                return new ApiResponse(HttpStatus.NO_CONTENT.value(), "No Data Found", null);
            } else {
                generateLog(Constant.SUCCESS, "total " + data.size() + " row fetch successfully");
                return new ApiResponse(HttpStatus.OK.value(), "Successfully Fetch Result", data);
            }
        }
        if (data.size() > 0) {
            generateLog(Constant.SUCCESS, "total " + data.size() + " row fetch successfully");
            return new ApiResponse(HttpStatus.OK.value(), "Successfully Fetch Result", data);
        } else {
            generateLog(Constant.FAIL, "No Data Found");
            return new ApiResponse(HttpStatus.NO_CONTENT.value(), "No Data Found", null);
        }
    }

    public static ApiResponse prepareCommonObjectResponse(Map<String, Object> data) {
        if (data != null && data.size() > 0) {
            generateLog(Constant.SUCCESS, "fetch successfully");
            return new ApiResponse(HttpStatus.OK.value(), "Successfully Fetch Result", data);
        } else {
            generateLog(Constant.FAIL, "No Data Found");
            return new ApiResponse(HttpStatus.NO_CONTENT.value(), "No Data Found", null);
        }
    }

    public static Map<String, Object> getCommonParam(FilterCriteria filterCriteria) {
        Map<String, Object> param = new LinkedHashMap<>();
        param.put("assesseeType", filterCriteria.getAssesseeType());
        filterCriteria.setAssesseeType(null);
        param.put("whereCondition", QueryBuilderUtil.createQueryCondition(filterCriteria));
        return param;
    }

    public static Map<String, Object> getCommonParamForAndCondition(FilterCriteria filterCriteria) {
        Map<String, Object> param = new LinkedHashMap<>();
        param.put("assesseeType", filterCriteria.getAssesseeType());
        filterCriteria.setAssesseeType(null);
        param.put("whereCondition", QueryBuilderUtil.createAndCondition(filterCriteria));
        return param;
    }

    public static Map<String, Object> prepareAssesseeParam(FilterCriteria filterCriteria, Pageable pageable) {
        Map<String, Object> param = new LinkedHashMap<>();
        param.put("queryType", filterCriteria.getQueryType());
        param.put("searchText", filterCriteria.getSearchText());
        filterCriteria.setQueryType(null);
        filterCriteria.setSearchText(null);
        try {
            param.put("param", QueryUtils.filterQueryBuilder(filterCriteria.getFilters()));
        } catch (Exception ex) {
        }
        param.put("dataPerPage", pageable.getPageSize());
        param.put("pageNo", pageable.getOffset());
        return param;
    }

    public static MapSqlParameterSource getMapSqlParamSource(String searchText) {
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("searchText", "%" + searchText.toLowerCase() + "%");
        return param;
    }

    public static Boolean convertIntegerToBoolean(Integer value) {
        if (value == 1) {
            return true;
        } else if (value == 0) {
            return false;
        } else {
            return null;
        }
    }

    public static <T> T nvl(T value) {
        if (value == null) {
            return null;
        } else {
            return value;
        }
    }


    public static void generateLog(String status, String message) {
        if (status.equals(Constant.SUCCESS)) {
            log.info("===========================REQUEST START HERE=================================");
            log.info("Request status => {}", Constant.SUCCESS);
            log.info("Final response message => {}", message);
            log.info("===========================REQUEST ENDS HERE=================================");
        } else {
            log.error("===========================REQUEST START HERE=================================");
            log.error("Request status => {}", Constant.FAIL);
            log.error("Final response message => {}", message);
            log.error("===========================REQUEST ENDS HERE=================================");
        }
    }

    public static Map<String, Object> pagedResponseFromProcedure(Map<String, Object> procedureResult, Pageable pageable) {
        Map<String, Object> response = new LinkedHashMap<>();
        if (procedureResult.containsKey("#result-set-1") && Objects.nonNull(procedureResult.get("#result-set-1"))) {
            response.put("content", procedureResult.get("#result-set-1"));
            response.put("size", pageable.getPageSize());
            response.put("number", pageable.getPageNumber());
            response.put("totalElements", procedureResult.get("totalCount"));
            try {
                response.put("totalPages", Math.ceil(((Number) procedureResult.get("totalCount")).longValue() / pageable.getPageSize()));
            } catch (Exception e) {
                response.put("totalPages", 0);
            }
        } else {
            response.put("content", new ArrayList<>());
            response.put("size", pageable.getPageSize());
            response.put("number", pageable.getPageNumber());
            response.put("totalElements", 0);
            response.put("totalPages", 0);
        }
        return response;
    }

    public static boolean isCellEmpty(Cell cell) {
        if (cell == null) { // use row.getCell(x, Row.CREATE_NULL_AS_BLANK) to avoid null cells
            return true;
        }
        if (cell.getCellType() == CellType.BLANK) {
            return true;
        }
        if (cell.getCellType() == CellType.STRING && cell.getStringCellValue().trim().isEmpty()) {
            return true;
        }
        return false;
    }

    public static boolean nonNullMapValue(Map<String, Object> map, String key) {
        return map.containsKey(key) && Objects.nonNull(map.get(key));
    }

    public Map<String, Object> durationCheck(String startDate, String endDate, String type, Double duration, String schedules) {
        Map<String, Object> result = new HashMap<>();
        result.put("duration", 0.0);
        result.put("actualDuration", 0.0);
        result.put("endDate", null);
        result.put("noOfClass", 0);
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat dayFormat = new SimpleDateFormat("EEEE");
            Date stDate = sdf.parse(startDate);
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> schedule = mapper.readValue(schedules, Map.class);

            Calendar cal = null;
            int dayAdd = 0;
            double durationComparer = 0.0;
            int noOfClass = 0;
            if (Objects.equals(type, "duration")) {
                while (durationComparer < duration) {
                    cal = Calendar.getInstance();
                    cal.setTime(stDate);
                    cal.add(Calendar.DATE, dayAdd);
                    for (Map.Entry<String, Object> day : schedule.entrySet()) {
                        if (Objects.equals(day.getKey(), dayFormat.format(cal.getTime()))) {
                            List<Map<String, Object>> times = (List<Map<String, Object>>) schedule.get(day.getKey());
                            for (Map<String, Object> tm : times) {
                                if (durationComparer < duration) {
                                    noOfClass++;
                                    durationComparer = durationComparer + Double.parseDouble(tm.get("duration").toString());
                                    result.put("duration", duration);
                                    result.put("actualDuration", durationComparer);
                                    result.put("endDate", sdf.format(cal.getTime()));
                                    result.put("noOfClass", noOfClass);
                                }
                            }
                        }
                    }
                    dayAdd++;
                }
            } else {
                boolean stopExecution = true;
                while (stopExecution) {
                    cal = Calendar.getInstance();
                    cal.setTime(stDate);
                    cal.add(Calendar.DATE, dayAdd);
                    stopExecution = Objects.equals(endDate, sdf.format(cal.getTime())) ? false : true;
                    for (Map.Entry<String, Object> day : schedule.entrySet()) {
                        if (Objects.equals(day.getKey(), dayFormat.format(cal.getTime()))) {
                            List<Map<String, Object>> times = (List<Map<String, Object>>) schedule.get(day.getKey());
                            for (Map<String, Object> tm : times) {
                                noOfClass++;
                                durationComparer = durationComparer + Double.parseDouble(tm.get("duration").toString());
                                result.put("duration", durationComparer);
                                result.put("actualDuration", durationComparer);
                                result.put("endDate", sdf.format(cal.getTime()));
                                result.put("noOfClass", noOfClass);
                            }
                        }
                    }
                    dayAdd++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    // This will return n number of sublists where each individual list has unique elements and the sublist are not mutually exclusive
    public static <T> List<List<T>> getSubListsOfUniqueItems(List<T> originalList, int numSublists, int sublistSize) {
        List<List<T>> sublists = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < numSublists; i++) {
            Set<T> uniqueItems = new HashSet<>();
            List<T> sublist = new ArrayList<>();

            while (uniqueItems.size() < sublistSize) {
                int randomIndex = random.nextInt(originalList.size());
                T item = originalList.get(randomIndex);
                if (uniqueItems.add(item)) {
                    sublist.add(item);
                }
            }

            sublists.add(sublist);
        }

        return sublists;
    }
}
