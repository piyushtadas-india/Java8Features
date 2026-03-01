package com.nit.stream;

import java.util.ArrayList;

// WAP to print all the numbers which are greater than 30


public class PrintGreterNum3 {

	public static void main(String[] args) 
	{
	   ArrayList<Integer> al = new ArrayList<>();
	   al.add(10);
	   al.add(20);
	   al.add(30);
	   al.add(40);
	   al.add(50);
	   
	   // shortcut way
   	al.stream().filter(e -> e > 30).forEach(e -> System.out.println(e));
	
   	   	
   	/* ----------------------------------------------------------------
   	 *   Stream<Integer> s =al.stream();
   	 * 
   	 * Predicate<Integer> p = (e) ->
   	 *   {  
   	 *       return e > 30;
   	 *       
   	 *    };
   	 *    
   	 *    
   	 *   Consumer<Integer> c = (e) ->
   	 *      { 
   	 *         System.out.println(e);
   	 *      };
   	 *      
   	 *      s.filiter(p).forEach(c);
   	 *      
   	 *      --------------------------------------------------
   	 */
   	
   	
   	
   	
   	
   	
   	
   	
   	
   	
   	
   	
   	
   	
   	
	}

}
