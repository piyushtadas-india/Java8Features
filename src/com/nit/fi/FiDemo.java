package com.nit.fi;


interface Myinter {
	// single abstract method
	void m1();

	default void m2() {
		System.out.println("Default Method inside FI");
	}
}

public class FiDemo implements Myinter {

	@Override
	public void m1() {
		System.out.println("it is interface method which is m1 method which is ovverride");
	}

	public static void main(String[] args) {
		FiDemo fi = new FiDemo();
		fi.m1();
		fi.m2();

	}

}
