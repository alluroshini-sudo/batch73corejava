package com.javaintroduction;

public class Student {
	
	int id;
	String name;
	
	Student(){
    id = 5404;
	name = "Roshini";
	id = 5406;
	name = "Mohith";
	}
	


	public static void main(String[] args) {
		System.out.println("main methos started !!");
		System.out.println("Student Data !!");
		
		
		
		Student r = new Student();
		
		
		
		System.out.println(r.id);
		System.out.println(r.name);
		
		Student m = new Student();
		
		
		
		System.out.println(m.id);
		System.out.println(m.name);
		System.out.println("main methos ended !!");
		
		
		
		
		
	}

}
