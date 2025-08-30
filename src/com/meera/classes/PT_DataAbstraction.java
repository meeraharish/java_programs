//abstract classes 
//note: we cannot make an object for an abstract class 
package com.meera.classes;
abstract class Animal2{
	Animal2(){
		System.out.println("you are creating a new animal");
	}
	abstract void walk();
	public void sleep() {
		System.out.println("sleeping ");
	}
}
class Dog2 extends Animal2{
	Dog2(){
		System.out.println("you are creating a dog");
	}
	void walk() {
		System.out.println("walking with four legs");
	}
	
}
class Human extends Animal2{
	void walk() {
		System.out.println("walking with two legs");
	}
}


public class PT_DataAbstraction {

	public static void main(String[] args) {
		Dog2 d=new Dog2();
		Human h=new Human();
		d.sleep();
		d.walk();
		h.walk(); 
		

	}

}
