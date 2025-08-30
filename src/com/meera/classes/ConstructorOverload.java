package com.meera.classes;
class Construct
{
	int a,b;
	Construct(){
		a=-1;
		b=-1;
	}
	Construct(int a,int b){
		this.a=a;
		this.b=b;
	}
	Construct(int a){
		this.a=a;
		this.b=a;
	}
	Construct(Construct obj){
		System.out.println("constructor:a= "+obj.a+" b= "+obj.b);
		this.a=obj.a;
		this.b=obj.b;
	}
	void display() {
		System.out.println("display():a= "+a+" b= "+b);
	}
}
public class ConstructorOverload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Construct obj1=new Construct();
		Construct obj2=new Construct(2,3);
		Construct obj3=new Construct(4);
		Construct obj4=new Construct(obj1);//copying content of obj1 to obj4
		obj1.display();
		obj2.display();
		obj3.display();
		obj4.display();
		
		
	}

}
