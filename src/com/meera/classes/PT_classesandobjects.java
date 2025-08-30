package com.meera.classes;
class Pen{
	String color;
	String type;
	
	public void write() {
		System.out.println("writing something ");
	}
	
}
class Student{ //class name must start with capital 
	String name;
	int age;
	
	public void StudentInfo() {
		System.out.println(this.name); // this is a reference variable that points to the current object 
	    System.out.println(this.age);
	}
}

public class PT_classesandobjects {

	public static void main(String[] args) {
		Pen pen1=new Pen(); //here pen1 is object of type Pen ,new keyword allocated memory for the object of type pen and Pen() calls the default constructor 
		
		pen1.color="blue";
		pen1.type="gel";
		System.out.println("color is "+pen1.color);
		pen1.write();
		
		Student s1=new Student();
		s1.age=12;
	    s1.name="meera";
		s1.StudentInfo();
		
		
	}
}


