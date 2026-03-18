package com.example_project;

public class Application {

	public static void main(String[] args) {
		System.out.println("Git Project");
		System.out.println("Login Feature");
		
		Person p = new Person();
		int a =p.add(15, 16);
		System.out.println(a);
	}
}

class Person{
	public int add(int a,int b) {
		return a+b;
	}
}
