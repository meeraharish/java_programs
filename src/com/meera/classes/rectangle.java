//printing area of rectangle
package com.meera.classes;
class area{ 
	double l;
	double b;
}


public class rectangle {

	public static void main(String[] args) {
		area obj1=new area();//object obj1 is created
		double area;
		obj1.l=12.0;
		obj1.b=5.0;
		area=obj1.l*obj1.b;
		System.out.println("area is "+area);
		

	}

}
