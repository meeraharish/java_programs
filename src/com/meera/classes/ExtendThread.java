//Program-3-Extending thread class 
package com.meera.classes;
class Newthread1 extends Thread{
	Newthread1(){
		super("Demo thread"); //naming the Thread class as Demo thread
		System.out.println("child thread: "+this);//this refers to newthread1's object
		//child thread gets same name as parent thread(extends)
		start();
//control returns to main after start is called and both child thread and main thread run simultaneously 
	}
	public void run() {
		try {
			for(int i=0;i<5;i++) {
				System.out.println("childthread: "+i);
				sleep(500);
			}
		}catch(InterruptedException e) {
			System.out.println("child thread interrupted");
		}
		System.out.println("exiting child thread");
	}
}
public class ExtendThread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Newthread1();
		try {
		for(int i=0;i<5;i++) {
			System.out.println("main thread: "+i);
			Thread.sleep(1000);
		}
	}catch(InterruptedException e) {
			System.out.println("main thread interrupted");
		}
		System.out.println("exitng main thread");
		}
	}
