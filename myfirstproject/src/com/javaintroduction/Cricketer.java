package com.javaintroduction;

public class Cricketer {
	
	int jno;
	String name;
	
	static int countryId;
	static String countryName;
	

	public static void main(String[] args) {
		System.out.println("main methos started !!");
		System.out.println("Indian Cricket Team !!");
		
		
		
		Cricketer msd = new Cricketer();
		
		countryId = 91;
		countryName = "India";
		
		System.out.println(countryId);
		System.out.println(countryName);
		
		msd.jno = 7;
		msd.name = "Mahendra singh Dhoni";
		
		System.out.println(msd.jno);
		System.out.println(msd.name);
		
		
	}

}
