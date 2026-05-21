package com.javaintroduction;

public class Hellovcube {
	static {
		method3();
	}
	void method1() {
		
		System.out.println("method1 is called");
		
	}
	void method2() {
		System.out.println("method2 is called");
		
	}
    static void method3() {
    	Hellovcube v = new Hellovcube();
    	v.method1();
    	v.method2();
    	
	
    	System.out.println("method3 is called");
    }
	public static void main(String[] args) {
		System.out.println("Hellovcube");
		
		

	}

}
