//1.super() used to call superclass constructor
//always super keyword exists in program by default
//-> every class (superclass and subclass) has a super() keyword by default:super();
//->by passing an arguement to super()(i.e,super(arg_list);) it calls the parameterized constructor of superclass 
package com.meera.classes;
class Mammal{
	
	Mammal(){
		System.out.println("in A");
	}
	Mammal(int n){
		System.out.println("in A int");
		System.out.println("age is "+n);
	}
}
class Cat extends Mammal{
	Cat(){
		super();//there by default 
		System.out.println("in B");
	}
	Cat(int n){
		super(n);//accesses the super class constructor with 1 parameter
		System.out.println("in B int");
	}
}
public class SuperKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cat obj1=new Cat(2);//Cat(2) calls cat(int n) then super(n)->Mammal(int n)->
		Cat obj2=new Cat(); 
		
		
	}

}
