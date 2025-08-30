package com.meera.classes;
class Abc{
	static int a;
	int b;
	static void display(Abc obj) {
		System.out.println("a= "+a);//we can access only static members in static method
		System.out.println("b= "+obj.b);//to access non-static members in a static method pass object instance
	}
	
}
public class Static {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Abc obj1=new Abc();
		Abc.a=10;
		obj1.b=20;
		System.out.println("a= "+Abc.a); //to access static variable use class name
		System.out.println("b= "+obj1.b);
		Abc.display(obj1);	
	}
}
