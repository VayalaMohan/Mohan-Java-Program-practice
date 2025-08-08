package com.basic.prog;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateUtil {

	public static void main(String[] args) throws ParseException {
		
		Calendar calender = Calendar.getInstance();
		
		Date before = calender.getTime();
		
		calender.add(Calendar.HOUR, 2);
		
		Date afetr = calender.getTime();
		
		Timestamp ts = new Timestamp(afetr.getTime());
		
		afetr = new Date(ts.getTime());
		
		//dateFormate
		DateFormat formate = new SimpleDateFormat("yyyy-MM-dd");
		formate.setCalendar(Calendar.getInstance());
		String stringDate = formate.format(afetr);
		afetr = formate.parse(stringDate);
		
	}
}
