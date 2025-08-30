//Method Overriding
package com.meera.classes;
class X{
	int a;
	
	void show() {
		System.out.println("a= "+a);
	}
}
class Y extends X{
	int b,c;
	
	@Override
	void show() {
		//super.show();//to show the content of overriden method 
		System.out.println("b="+b+" c= "+c);
	}
}
public class MethodOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Y obj1=new Y();
		//X obj2=new X();
		obj1.b=10;
		obj1.c=20;
		obj1.a=2;
		obj1.show(); //will override and display show() of subclass Y
		
	}

}
