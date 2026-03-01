package com.nit.stream;

import java.util.ArrayList;
import java.util.stream.Stream;

// WAP to sort an arraylist containg integer values

public class SortArrayListIntValue7 {

	public static void main(String[] args) {
	ArrayList<Integer> al = new ArrayList<>();
	al.add(100);
	al.add(25);
	al.add(30);
	al.add(10);
	al.add(0);
	al.add(60);

	
	 // asseding order
	// Stream s = al.stream();
	// s.sorted().forEach(e -> System.out.println(e));
		
	 // descending order
	Stream<Integer> s = al.stream();
	s.sorted((x,y) -> -x.compareTo(y)).forEach(e->System.out.println(e));
	}

}
