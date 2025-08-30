package com.meera.classes;
abstract class callme{
	abstract void callmenow();
	
}
class call extends callme{
	void callmenow() {
		System.out.println("hello");
	}
}
public class AbstractClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		callme ob=new call();
		ob.callmenow();
	}

}
