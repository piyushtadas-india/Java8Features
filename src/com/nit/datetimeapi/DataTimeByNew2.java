package com.nit.datetimeapi;

import java.time.LocalDate;

public class DataTimeByNew2 {

	public static void main(String[] args) {
		
		LocalDate ld1 = LocalDate.now();  // yyyy-MM-dd
		System.out.println(ld1);
	
		System.out.println("------------------------------------------------");
		
		LocalDate ld = LocalDate.now();
		System.out.println(ld.getDayOfMonth());
		System.out.println(ld.isLeapYear());
		System.out.println(ld.getDayOfYear());
		
		
		
	}

}
