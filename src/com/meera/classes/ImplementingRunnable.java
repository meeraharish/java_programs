//Program-2) Implement runnable
package com.meera.classes;
class Newthread implements Runnable{
	Thread t;
	Newthread(){
	t=new Thread(this,"Demo thread "); //here,this refers to the Newthread class's object,and Demo thread is name given to thread t
	//here we are saying that when t.start is called,it will execute the run() method of the newThread instance
	System.out.println("child thread "+t); //newthread's instance name is Demo Thread
	System.out.println(t.getName());
	t.start(); //when start() is called ,control returns back to main function ,so the child thread and main thread are executing simultaneously 
	
	}
	public void run() {
		try {
			for(int i=0;i<5;i++) {
				System.out.println("child thread "+i);
				Thread.sleep(500); //child thread sleeping(t)
			}
		}catch(InterruptedException e) {
			System.out.println("child interrupted");
		}
		System.out.println("exiting child thread ");
	}
	
}
public class ImplementingRunnable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Newthread(); //creating an instance of Newthread class 
		try {
			for(int i=0;i<5;i++) {
				System.out.println("main thread "+i);
				Thread.sleep(1000);//main thread sleeping 
			}
		}catch(InterruptedException e) {
			System.out.println("main thread interrputed");
		}
		System.out.println("exiting main thread");
	}

}
//note- here ,output keeps varying based on execution environment 