package com.nit.fi;


interface Myinterface2
{
	public abstract void p1();
}


public class FIDemoOne implements Myinterface2 {
 
	public void p1(){
		System.out.println("interface method which is ovveride in main method");
	}
	
	public static void main(String[] args) {
		FIDemoOne f1 = new FIDemoOne();
		f1.p1();
	}

}
