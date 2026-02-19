package com.chakray.Util;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;


public class DateUtil {
    public static String getMadagascarTime(){
        ZoneId zoneId = ZoneId.of("Indian/Antananarivo");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-mm-yyyy HH:mm");

        return LocalDateTime.now(zoneId).format(formatter);
    }

}
