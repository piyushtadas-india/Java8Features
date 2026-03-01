package com.nit.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

// How to get stream object(instance)

public class StreamDemo1 {
	public static void main(String[] args) {
         ArrayList<Integer> al = new ArrayList<>();
         al.add(10);
         al.add(20);
         al.add(30);
         al.add(40);
         al.add(50);
         al.add(60);
         
         // we use only 1st way in every where
         
         // 1st way to get Stream object for collection
       //  Stream<Integer> s1 = al.stream();
        // s1.forEach(e-> System.out.println(e));
         
         
         // 2nd way to get Stream Object(instance) for collection
         // Stream s2=Stream.of(al);
         //  s2.forEach(e->System.out.println(e));
         
         // 3rd way to get Stream Object(instance) for collection
         //Stream s3 = Stream.of(100,200,300,400,500);
  //       Stream s3 = Stream.of("piyush","tushar","ram","lakshman", "raghunath");
  //       s3.forEach(e->System.out.println(e));
         
         
         
        // 4th way to get Stream object for Array 
   /*      int arr[] = {600,700,800,900,1000};
         IntStream s4 = Arrays.stream(arr);
         s4.forEach(e->System.out.println(e));
         */ 
         
         
         // 5th way to get Stream empty obj
   //      Stream s5 = Stream.empty();
         
         
         // 6th way to get Stream obj
         Stream s6 = Stream.builder().build();
         
         
         
         
         
         
	}

}
