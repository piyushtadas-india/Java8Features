package com.nit.fi.funcation;

import java.util.function.Function;

// Add string by using concat () 

public class ConcateStringDemo2 {
	public static void main(String[] args) {
		
    /*  Function<String, String > f = str -> str.concat(" is java developer");
      System.out.println(f.apply("Piyush "));
      System.out.println(f.apply("Tushar "));
      */ 
		

		// calculate string length
		
		Function<String, Integer> f = str -> str.length();
		System.out.println(f.apply("Piyush"));
		
	}
	 }
      
    