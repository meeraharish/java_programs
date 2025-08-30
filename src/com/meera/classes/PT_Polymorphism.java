//compile time polymorphism or function overloading
package com.meera.classes;
class Student2{
	int age;
	String name;
	public void StudentInfo(String name) { //same method name and different parameters
		System.out.println("name is "+name);
	}
	public void StudentInfo(int age) {    
		System.out.println("age is "+age);
	}
	public void StudentInfo(int age,String name) {
		System.out.println("age is "+age+" name is "+name);
	}
	
}
public class PT_Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student2 s1=new Student2();
		s1.name="abc";
		s1.age=13;
		s1.StudentInfo(s1.name);
		s1.StudentInfo(s1.age);
		s1.StudentInfo(s1.age,s1.name);
	}

}
