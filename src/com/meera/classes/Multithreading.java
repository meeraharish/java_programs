// program-creating multiple threads

package com.meera.classes;
class Newthread2 implements Runnable{
	Thread t;
	String name;
	Newthread2(String name){
		this.name=name;
		t=new Thread(this,name);
		System.out.println("new thread: "+t);
		t.start();
	}
	public void run() {
		try {
			for(int i=0;i<5;i++) {
				System.out.println(name+": "+i);
				Thread.sleep(500);
			}	
		}catch(InterruptedException e) {
			System.out.println("child thread interrupted ");
		}
		System.out.println("exiting "+name);
	}
	
}
public class Multithreading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Newthread2("one");
		new Newthread2("two");
		new Newthread2("three");
		try {
			Thread.sleep(10000); //main thread sleeps till all threads finish execution
		}catch(InterruptedException e) {
			System.out.println("main thread interrputed");
		}
		System.out.println("exiting main thread");
	}

}
