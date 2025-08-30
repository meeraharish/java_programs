//Inheritance program 1 example
package com.meera.classes;
class A{
	int a;
	int b;
}
class B extends A{
	int c;
	void displayc() {
		System.out.println("c= "+c);
		System.out.println("a= "+a+" b= "+b);
		
	}

	void multiply() {
		System.out.println("a*b*c= "+a*b*c);//accessing superclass members in subclass method
	}
}
public class Inheritence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		B obj1=new B();//object of class B can access members of class A(inheritance)
		
		obj1.a=2;
		obj1.b=4; /*here if b is a private member of superclass A so it cannot be accessed
		by a object of subclass B*/
		obj1.c=3;
		obj1.displayc();
		
		obj1.multiply();
		
		
	}

}
