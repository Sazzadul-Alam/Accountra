package com.datasoft.ledgerLogic.server.commons.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Test {
    public static void main(String [] arg) throws ParseException {
        String x = "2022-09-11 11:30:00 AM";
        LocalDate dateObj = LocalDate.now();
        String date = dateObj.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        Date y = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss aa").parse(x);
        System.out.println(y);
    }
}
