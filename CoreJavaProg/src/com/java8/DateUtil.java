package com.java8;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZonedDateTime;

public class DateUtil {

	public static void main(String[] args) {

		Clock clock = Clock.systemDefaultZone();
		LocalDate ld = LocalDate.now();
		LocalTime lt = LocalTime.now();
		LocalDateTime ldt = LocalDateTime.now();
		System.out.println("LocalDate : "+ ld);
		System.out.println("LocalTime : "+ lt);
		System.out.println("LocalDateTime : "+ ldt);
		Instant  clock2 = clock.instant();
		System.out.println("clock : "+ clock2);
		System.out.println("clock instant : "+ clock.instant());
		ZonedDateTime zone = ZonedDateTime.now();
		System.out.println("Zone time : "+ zone.getYear());
		//Difference
		LocalDate br = LocalDate.of(1990, 8, 4);
		LocalDate today = LocalDate.now(); 	
		Period pr = Period.between(br, today);
		Duration dr = Duration.between(lt, LocalTime.now());
		
		System.out.printf("Year %d : month %d  days %d",pr.getYears(), pr.getMonths(), pr.getDays());
		System.out.printf("Year %d : month %d  days %d",dr.toHours(), dr.toMinutes(), dr.toNanos());
		
		
	}
}
