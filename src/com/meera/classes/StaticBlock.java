/*static block concept -first static is called then it goes to main
function then calls display() function*/
package com.meera.classes;
class Stat{
	static int a;
	int b;
	int c;
	static {
		System.out.println("static block initialised ");
		a=3;
		System.out.println("a= "+a);
	}
	void display() {
		System.out.println("method initialised ");
		
		System.out.println("b= "+b);
		System.out.println("c= "+c);
	}
}
public class StaticBlock {

	public static void main(String[] args) {
		Stat obj1=new Stat();
		obj1.b=10;
		obj1.c=20;
		obj1.display();
		Stat obj2=new Stat();
		obj2.b=12;
		obj2.c=13;
		obj2.display();
		//Stat.a=13;
		System.out.println("a= "+Stat.a);
	}

}
