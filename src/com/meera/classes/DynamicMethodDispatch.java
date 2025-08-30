package com.meera.classes;
class A{
	void callme() 
	{
		System.out.println("in A");
	}
}
class B extends A{
	void callme() 
	{
		System.out.println("in B");
	}
}
class C extends B{
	void callme() 
	{
		System.out.println("in C");
	}
}
public class DynamicMethodDispatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*A a=new A();
		B b=new B();
		C c=new C();
		A obj;
		obj=a;
		obj.callme();
		obj=b;
		obj.callme();
		obj=c;//B's method
		obj.callme(); //C's method
		*/
		A ob=new B();
		ob.callme();
		
	}

}
