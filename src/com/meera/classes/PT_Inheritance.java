//4 types : Single level inheritance ,multi level inheritance ,heirarchical and hybrid 
package com.meera.classes;
class Shape{
	String color;
	public void area() {
		System.out.println("display something ");
	}
	
}
class Triangle extends Shape{ //triangle inherits the properties of shape class so it can access all the methods and variables of the parent class
	public void area(int b,int h) {
		System.out.println(1/2*b*h);
	}
}
class Circle extends Shape{
	public void area(int r) {
		System.out.println(3.14*r*r);
	}
}
public class PT_Inheritance {

	public static void main(String[] args) {
		Triangle t1=new Triangle();
		t1.color="red";

	}

}
