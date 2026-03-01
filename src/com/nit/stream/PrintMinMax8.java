package com.nit.stream;

import java.util.ArrayList;
import java.util.stream.Stream;

// WAP to get minimum and maximum element in an arraylist

public class PrintMinMax8 {
	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(40);
		al.add(20);
		al.add(50);
		al.add(30);
		
		Stream<Integer> s = al.stream();
	//	int min = s.min((x,y)->x.compareTo(y)).get();
	//	System.out.println("minimum element is : " + min);
       
		int max = s.max((x,y) -> x.compareTo(y)).get();
		System.out.println("MAXimum element is : " + max);
	}

}
