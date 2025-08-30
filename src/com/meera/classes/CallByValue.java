package com.meera.classes;
class swap{
	
	void swaps(int x,int y) {
		int temp;
		temp=x;
		x=y;
		y=temp;
	}
}
public class CallByValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		swap obj1=new swap();
		int a=10;
		int b=20;
		System.out.println("before function call a = "+a+" and b= "+b);
		obj1.swaps(a,b);
		System.out.println("after function call a= "+a+" b= "+b);
	}

}
