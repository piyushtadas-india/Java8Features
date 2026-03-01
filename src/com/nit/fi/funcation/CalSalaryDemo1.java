package com.nit.fi.funcation;

// calculate annual salary

import java.util.function.Function;

public class CalSalaryDemo1 {
	public static void main(String[] args) {
		
		Function<Integer, Integer> f = sal -> sal * 12;
		
		System.out.println(f.apply(10000)  + " LPA packeg 1 ");
		System.out.println(f.apply(40000)  + " LPA packeg 2 ");


	}
 
}