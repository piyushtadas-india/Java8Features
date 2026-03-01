package com.nit.fi.consumer;

import java.util.function.Consumer;

public class ConsumerDemo1 {
	public static void main(String[] args) {
       Consumer<String> c = str -> System.out.println("hi : "+str.concat("@gmail.com"));	
       c.accept("Piyush");
		
	}

}
   