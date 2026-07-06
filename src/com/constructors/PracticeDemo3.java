package com.constructors;

class parent{
	String name;
	int age;
	String job;
	parent(){
		this("Lucky",20);
		System.out.println("No arg Constructor called");
	}
	parent(String name,int age){
		this(name,age,"IT employee");
		System.out.println("2 arg Constructor called");
	}
	 parent(String name, int age, String job) {
		this.name = name;
		this.age = age;
		this.job = job;
	}
	 public static void main(String[] args) {
		 System.out.println("Main method started");
		 parent p = new parent();
		 p.display();
	 }
	void display() {
		System.out.println("Name of the parent :"+this.name);
		System.out.println("Age of the parent :"+this.age);
		System.out.println("Job of the parent :"+this.job);
	}
}
public class PracticeDemo3 extends parent{

	public static void main(String[] args) {
		

	}

}
