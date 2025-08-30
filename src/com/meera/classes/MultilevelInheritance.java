package com.meera.classes;
class Animal{
	void eat() {
		System.out.println("yum yum");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("bark bark!!");
		
	}
}
class Babydog extends Dog{
	void weep() {
		System.out.println("weep weep!");
	}
}
public class MultilevelInheritance {
	public static void main(String[] args) {
		Animal obj1=new Animal();
		Dog obj2=new Dog();
		Babydog obj3=new Babydog();
		System.out.println("Animal:");
		obj1.eat();
		System.out.println("Dog:");
		obj2.eat();
		obj2.bark();
		
		System.out.println("BabyDog:");
		obj3.eat();
		obj3.bark();
		obj3.weep();
	}

}
