package com.nit.fi.predicates;
import java.util.function.Predicate;

//Check if a number is even

public class CheckEvenNum1 {
	public static void main(String[] args) {
		
		Predicate<Integer> isEven = no -> no % 2 == 0;
		System.out.println("Is 10 even? " + isEven.test(10)); // true 
		
	}

}
 