package com.nit.stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// WAP to print the sum of all the even number in a arraylist

public class PrintSumOfEvenNum {
	public static void main(String[] args) 
	{ 
		ArrayList<Integer> al = new ArrayList<>();
		al.add(1);
		al.add(4);
		al.add(2);
		al.add(5);
		al.add(3);
		
		Stream<Integer> s = al.stream();
		List l=s.filter(e -> e%2==0).collect(Collectors.toList());
		System.out.println(l);
	
	}

}
