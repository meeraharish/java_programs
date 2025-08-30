//dyanamic method dispatch and method overriding
package com.meera.classes;
class Figure{
	double dim1;
	double dim2;
	Figure(double a,double b){
		dim1=a;
		dim2=b;
	}
	void area() {
		System.out.println("area undefined");
	}
}
class Rectangle extends Figure{
	Rectangle(double a,double b){
		super(a,b);
	}
	void area() {
		
		System.out.println("area= "+(dim1*dim2));
	}
}
class Triangle extends Figure{
	Triangle(double a,double b){
		super(a,b);
	}
	@Override
	void area() {
		
		System.out.println("area= "+(0.5*dim1*dim2));
	}
}
public class MethodOverriding1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Figure obj=new Figure(2.0,4.0);
		Rectangle obj1=new Rectangle(3.0,2.0);
		Triangle obj2=new Triangle(2.0,3.0);
		//obj1.area();//rect
		//obj2.area();//tri
		//Dynamic method dispatch
		Figure r;
		r=obj;
		r.area(); //area undefined
		r=obj1;
		r.area(); //rect area
		r=obj2;
		r.area(); //tri area
		
	}

}
