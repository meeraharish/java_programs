package com.meera.classes;
interface Callme{
	int age=12;//final and static
	void callme(); //public and abstract
}
class Client implements Callme{ //class implements interface
	public void callme() { //always method declared in interface should be public
		System.out.println("hello ,in class client");
	}
	//we can also implement other methods in class implementing an interface
	void show() {
		System.out.println("in show ,in class client ");
	}
}
class Clientone implements Callme{
	public void callme() {
		System.out.println("hello ,in class clientone ");
	}
	void show() {
		System.out.println("in show ,in class cleintone");
	}
}
public class InterfaceProgram1 {

	public static void main(String[] args) {
		Client a=new Client();
		Clientone b=new Clientone();
		Callme obj; //cannot create object of an interface
		//obj is a reference to interface Callme
		obj=a;//obj refers to object of class CLient
		obj.callme();
		//obj.show(); //error because we cannot access show() using an interface reference not declaring that method
		obj=b;
		obj.callme();
		b.show();
		//a.callme();
		
		
		
	}

}
