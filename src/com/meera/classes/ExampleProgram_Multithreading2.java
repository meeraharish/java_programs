//Write a program to create two threads  
//one to print numbers in original order and other to reverse order from 
//1 to 50.   
package com.meera.classes;
class Newthread5 implements Runnable{
	Thread t;
	Newthread5(String threadname){
		t=new Thread(this,threadname);
		System.out.println("child thread: "+t);
		t.start();
		
	}
	public void run() {
		try {
			if(t.getName()=="order") {
				for(int i=1;i<=5;i++) {
					System.out.println("child thread: "+t.getName()+": "+i);
					Thread.sleep(500);
				}
			}
			else if(t.getName()=="reverse") {
				for(int i=5;i>=1;i--) {
					System.out.println("child thread: "+t.getName()+": "+i);
					Thread.sleep(500);
				}
			}
		}catch(InterruptedException e) {
			System.out.println("child thread "+t.getName()+" interrupted");
		}
		System.out.println("exiting child thread "+t.getName());
	}
}
public class ExampleProgram_Multithreading2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Newthread5 ob1=new Newthread5("order");
		Newthread5 ob2=new Newthread5("reverse");
		System.out.println(ob1.t.isAlive());
		System.out.println(ob2.t.isAlive());
		try {
		
			//Thread.sleep(1000);
			ob1.t.join();
			ob2.t.join();
			System.out.println(ob1.t.isAlive());
			System.out.println(ob2.t.isAlive());
			
		}catch(InterruptedException e) {
			System.out.println("main thread interrupted ");
		}
		
		System.out.println("exitng main thread ");
	}

}
