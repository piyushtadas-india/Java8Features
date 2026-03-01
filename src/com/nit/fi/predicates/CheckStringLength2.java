package com.nit.fi.predicates;

import java.util.function.Predicate;

// Check if a string length

public class CheckStringLength2 {
	public static void main(String[] args) {

		Predicate<String> p = str -> str.length() > 7; // > (greater than 7 )
		System.out.println(p.test("piyush"));     // false
		System.out.println(p.test("piyushtadas")); // true 


	}

}

