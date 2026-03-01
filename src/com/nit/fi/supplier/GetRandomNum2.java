package com.nit.fi.supplier;

import java.util.function.Supplier;

public class GetRandomNum2 {
	public static void main(String[] args) {
		
		Supplier<String> s = () ->
		{
			String name[] = {"piyush", "tushar", "durgesh", "ram", "hanumanji"};
			int i = (int) (Math.random()*4);
			return name[i];
            
		};
	System.out.println(s.get());
		
	}

}
