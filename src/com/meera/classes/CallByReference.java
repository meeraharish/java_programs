package com.meera.classes;
class Swap
{
	int a;
	int b;
	void swaps(Swap ob) 
	{
		int temp;
		temp=ob.a;
		ob.a=ob.b;
		ob.b=temp;
	}
}
public class CallByReference {
	public static void main(String[] args) {
		Swap obj1=new Swap();
		obj1.a=10;
		obj1.b=20;
		System.out.println("before function call: a= "+obj1.a+" b= "+obj1.b);
		obj1.swaps(obj1);
		System.out.println("after function call: a= "+obj1.a+" b= "+obj1.b);
		
	}

}
