package com.meera.classes;
class square{
	int l;
	//introducing methods
	int area(int a) {
		return(a*a);
		
		//System.out.println("area= "+l*l);
	}
	
}


public class SimpleClassProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		square obj1=new square();
		//square obj2=obj1;//obj2 is referring to obj1's content
		//obj2 is pointing to content of obj1 so whatever change is made to content of obj1 will be made to obj2
		
		obj1.l=12;
		int a=obj1.area(4);
		
		float perimeter=obj1.l*4;
		System.out.println("area= "+a);
		System.out.println("perimeter= "+perimeter);
		
	}

}
