package com.javaintroduction;

public class Count {
	
	static int count=10;
	
	{
		count = count+4;
	}

	public static void main(String[] args) {
		Count c = new Count();
		Count c1 = new Count();
		System.out.println(count);
	
	}

}
