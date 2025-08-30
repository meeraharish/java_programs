package com.meera.classes;
class ABC{
	int a;
	ABC(int a){
		this.a=a;
	}
	ABC increment() {
		ABC temp = new ABC(a+10);
		return temp; //RETURN OBJECT
	}
}
public class ObjectReturn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ABC obj1=new ABC(2);
		ABC obj2=obj1.increment();
		System.out.println("a= "+obj1.a);//2
		System.out.println("new a= "+obj2.a);//12
		obj2 = obj2.increment();//in obj2 12 is stored ,now 12+10=22
		System.out.println("a= "+obj2.a);
	}

}
