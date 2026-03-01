package com.nit.fi.supplier;

import java.util.function.Supplier;

public class SupplierDemo1 {
	public static void main(String[] args) {

		Supplier<Integer> s = () -> (int) (Math.random() * 100);
		System.out.println(s.get());
	}

}
