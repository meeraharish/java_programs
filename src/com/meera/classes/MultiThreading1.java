package com.meera.classes;
class Hi extends Thread{
	public void run() {
		for(int i=1;i<=10;i++) {
		System.out.println("Hi ");
	}
	}
};
class Hello extends Thread{
	public void run() {
		for(int i=1;i<=10;i++) {
		
		System.out.println("Hello ");
		}
	}
};
public class MultiThreading1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hi obj1=new Hi();
		Hello obj2=new Hello();
		obj1.start();
		obj2.start();
		

	}

}
