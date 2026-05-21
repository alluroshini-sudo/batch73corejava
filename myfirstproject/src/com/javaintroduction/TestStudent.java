package com.javaintroduction;

public class TestStudent {
	int sId;
	String sName;
	void Display() {
		System.out.println("display method called");
		
		}
	
	@Override
	protected void finalize() throws Throwable {
		
		System.out.println("finalize method called");
	}
	
	

	public static void main(String[] args) {
		System.out.println("main method started");

		TestStudent s1 = new TestStudent();
		TestStudent s2 = new TestStudent();
		TestStudent s3 = new TestStudent();
		s1 = null;
		s2 = null;
		s3 = null;
		System.gc();
		s1 = s2;
		s2 = s3;
				
		 
	}

}
