package com.nit.stream;

import java.util.ArrayList;
import java.util.stream.Stream;

// WAP to get the first character  of each name

//WAP to replace the a charcter with z character

public class PrintFirstCharecterName6 {

	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<>();
		al.add("deepak");
		al.add("deepesh");
		al.add("amit");
		al.add("rahul");
		al.add("ankit");
		
		Stream<String> s = al.stream();
	//	s.map(e->e.charAt(0)).forEach(e->System.out.println(e));

     //  String name = "piyush";
      //  System.out.println(name.replace("p", "a"));		
		
	s.map(e -> e.replace("a", "z")).forEach(e -> System.out.println(e));
		
		
	}

}
