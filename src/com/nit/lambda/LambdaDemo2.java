package com.nit.lambda;

@FunctionalInterface
interface my {
	void add(int a, int b);

}

public class LambdaDemo2 {
 
	public static void main(String[] args) {
		 
		my t = (a, b)-> System.out.println(a+b);
        t.add(10, 30);		
	}
}
