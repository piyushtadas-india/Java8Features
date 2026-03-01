package com.nit.datetimeapi;

// it is old way to calculate date and times

import java.text.SimpleDateFormat;
import java.util.Date;

//  how to get data and time by using java.util package
 
public class oldPackageDemo1 {
	public static void main(String[] args) {
		Date d = new Date();
	//	System.out.println(d);
		
 //  get the data 		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String currentdate = sdf.format(d);
		System.out.println(currentdate);
	
// how to get time 
		SimpleDateFormat sdf1 = new SimpleDateFormat("HH:mm:ss ");
		String ct = sdf1.format(d);
		System.out.println(ct);
	
	
	
//    HH = 24 hr
//    hh = 12 hr
//    mm = minutes
//    MM = months
 		
	
	
	}
	
	
	
	

}
