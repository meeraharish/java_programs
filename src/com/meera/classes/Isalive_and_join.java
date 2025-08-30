package com.meera.classes;
class Newthread4 implements Runnable{
	Thread t;
	String name;
	Newthread4(String name){
		this.name=name;
		t=new Thread(this,name);
		System.out.println(name+": "+t);
		t.start();
	}
	public void run() {
		try {
			for(int i=0;i<5;i++) {
				System.out.println(name+":"+i);
				Thread.sleep(500);
			}
		}catch(InterruptedException e) {
			System.out.println("child thread "+name+"interrupted");
		}
		System.out.println("exiting child thread "+name);
	}
}
public class Isalive_and_join {

	public static void main(String[] args) {
		Newthread4 ob1=new Newthread4("one"); //thread1
		Newthread4 ob2=new Newthread4("two");
		Newthread4 ob3=new Newthread4("three");
		//we need to create objects of each thread in order to call join() and isAlive()
		//note-join() and sleep() throws InterruptedException 
		System.out.println(ob1.t.isAlive());
		System.out.println(ob2.t.isAlive());
		System.out.println(ob3.t.isAlive());
		try {
			System.out.println("waiting for threads to finish");
			ob1.t.join(); //main thread waits for thread1 to complete execution then it executes its code
			ob2.t.join();
			ob3.t.join();
			//by doing this,main thread will get executed only once all the threads finish execution
			//if we didnt use join() then bye!! will be printed somewhere in between as even main thread is executing simultaneously with other threads
			
			
		}catch(InterruptedException e) {
			System.out.println("main thread interrupted ");
		}
		System.out.println(ob1.t.isAlive());
		System.out.println(ob2.t.isAlive());
		System.out.println(ob3.t.isAlive());
		System.out.println("bye!!");
	}

}
