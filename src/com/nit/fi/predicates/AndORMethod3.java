package com.nit.fi.predicates;

import java.util.function.Predicate;

// check multiple condition by using and () method

public class AndORMethod3 {
public static void main(String[] args) {
	
	Predicate<String> p1 = pass -> pass.length() > 6;
	Predicate<String> p2 = pass -> pass.equals("admin@123");
  
	 // it check separately
   //  System.out.println(p1.test("abc1234"));  // true
   // System.out.println(p2.test("piyush@123")); // false

	    // and() method
  //     Predicate p = p1.and(p2);
   //     System.out.println(p.test("admin@123"));  // true

        
       // or() method
       Predicate p = p1.or(p2);
       System.out.println(p.test("admin@123"));
       
}
}
