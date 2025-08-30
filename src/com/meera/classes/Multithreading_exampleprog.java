//Write a java program to spawn 2 threads from main. One thread generates odd numbers
//from 1 to 10 and finds sum. Other thread generates even numbers from 1 to 10 and 
//finds sum. The main thread should wait for the threads to complete and then find 
//total sum of odd and even numbers.
package com.meera.classes;
class Even implements Runnable{
	Thread t;
	int sum;
	String name;
	Even(String name){
		this.name=name;
		t=new Thread(this,name);
		System.out.println("child thread: "+t);
		t.start();
		
	}
	public void run() {
		try {
			for(int i=1;i<=10;i++) {
				if(i%2==0) {
					System.out.println(name+": "+i); 
					sum=sum+i;
					Thread.sleep(500);
				}
				
			}
			System.out.println("sum: even= "+sum);
		}catch(InterruptedException e) {
			System.out.println("child thread: even interrupted");
		}
		System.out.println("exiting even child thread");
	}
}
class odd implements Runnable{
	Thread t;
	int sum;
	String name;
	odd(String name){
		this.name=name;
		t=new Thread(this,name);
		System.out.println("child thread: "+t);
		t.start();
		
	}
	public void run() {
		try {
			for(int i=1;i<=10;i++) {
				if(i%2!=0) {
					System.out.println(name+": "+i); 
					sum=sum+i;
					Thread.sleep(500);
				}
				
			}
			System.out.println("sum:odd= "+sum);
		}catch(InterruptedException e) {
			System.out.println("child thread:"+name+"interrupted");
		}
		System.out.println("exiting"+name+"child thread");
	}
}
public class Multithreading_exampleprog {
	public static void main(String[] args) {
		Even ob1=new Even("even");
		odd ob2=new odd("Odd");
		try {
			
			ob1.t.join();
			ob2.t.join();
		}catch(InterruptedException e) {
			System.out.println("main thread interrputed");
		}
		int sum=ob1.sum +ob2.sum;
		System.out.println("total sum= "+sum);
		System.out.println("bye");
	}

}
