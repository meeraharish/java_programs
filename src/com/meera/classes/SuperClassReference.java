package com.meera.classes;
class refer{
	int a;
	void disp() {
		System.out.println("a= "+a);
	}
}
class reference extends refer{
	int b;
	void disp() {
		System.out.println("a="+a);
	}
}
public class SuperClassReference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		refer ob=new reference();
		ob.a=2;
		ob.disp();
		//System.out.println("b=");
		
	}

}
