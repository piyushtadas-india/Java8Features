package com.nit.stream;

import java.util.ArrayList;
import java.util.stream.Stream;

public class PrintAllString4 {

// WAP to Print all the string values whose length is greater than 5 
//	(deepak,deepesh, amit, rahul, ankit)  --> deepek, deepesh
	
	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<>();
		al.add("deepak");
		al.add("deepesh");
		al.add("amit");
		al.add("rahul");
		al.add("ankit");
		
		Stream<String> s = al.stream();
		s.filter(e -> e.length() > 4).forEach(e -> System.out.println(e));
	}

}
