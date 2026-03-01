package com.nit.stream;

import java.util.ArrayList;
import java.util.stream.Stream;

// WAP to print all the names whose name starts with d

public class NameStartWithd5 {
	public static void main(String[] args) 
	{
		ArrayList<String> al = new ArrayList<>();
		al.add("deepak");
		al.add("deepesh");
		al.add("amit");
		al.add("rahul");
		al.add("ankit");

		Stream<String> s = al.stream();
		s.filter(e -> e.startsWith("a")).forEach(e->System.out.println(e));
		
	}
	
	

}
