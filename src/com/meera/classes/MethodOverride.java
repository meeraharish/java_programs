package com.meera.classes;
class shape{
	int dim1,dim2;
	shape(int a,int b){
		dim1=a;
		dim2=b;
	}
	void area() {
		System.out.println("area undefined");
	}
}
class rect extends shape{
	rect(int a,int b){
		super(a,b);
	}
	void area() {
		System.out.println("area= "+dim1*dim2);
	}
}
class triangle extends shape{
	triangle(int a,int b){
		super(a,b);
	}
	void area() {
		System.out.println("area="+0.5*dim1*dim2);
	}
}
public class MethodOverride {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		shape obj=new shape(1,2);
		triangle obj1=new triangle(3,4);
		rect obj2=new rect(4,5);
		shape a;
		a=obj;
		a.area();
		a=obj1;
		a.area();
		a=obj2;
		a.area();
	}

}
