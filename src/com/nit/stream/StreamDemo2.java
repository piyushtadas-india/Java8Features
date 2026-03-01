package com.nit.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// WAP to get all the even numbers in an arraylist
// WAP to count all the even number in an arraylist

public class StreamDemo2 {

	public static void main(String[] args) {
		 ArrayList<Integer> al = new ArrayList<>();
         al.add(10);
         al.add(20);
         al.add(33);
         al.add(40);
         al.add(55);
        
 /*      //------------- without using stream api ----------------------------
         // collections and simple logic
         for(int i:al) {
        	 if(i%2==0) {
        		 System.out.println(i);
        	 }
         }
*/
         
         
         
  /*       //--------------------------- using stream api(1st part)-------------------------
         
         Stream<Integer> s=al.stream();
         List l=s.filter(e->e%2==0).collect(Collectors.toList());
         System.out.println(l);
    */
         
         
         
         
    
   /*     //--------------------------- using stream api(2nd part)-------------------------
         
         Stream<Integer> s=al.stream();
         s.filter(e->e%2==0).forEach(e->System.out.println(e));
    
     */
         
         
         
         
         
         
 //--------------------------- using stream api( 3rd part)-------------------------
         
  //       al.stream().filter(e -> e % 2==0).forEach(e->System.out.println(e));
    
         
         
         
         
     // --------------------Count even Number --------------------------
       System.out.println(  al.stream().filter(e-> e % 2 == 0).count());
         
         
         
         
	}

}
