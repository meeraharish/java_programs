package com.meera.classes;
class Animal{
	void eat() {
		System.out.println("yum yummm!!!");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("bark!!");
	}
}
class cat extends Animal{
	void meow() {
		System.out.println("meow!!");
	}
}
public class HierarchicalInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal ob1=new Animal();
		Dog ob2=new Dog();
		cat ob3=new cat();
		System.out.println("animal:");
		ob1.eat();
		System.out.println("dog:");
		ob2.eat();
		ob2.bark();
		System.out.println("cat:");
		ob3.eat();
		ob3.meow();
	}

}
