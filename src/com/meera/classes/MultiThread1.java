//Program-1 )Main thread 
//we can use thread class in main function without extending it or defining it 
//this is because,Thread class belongs to java.lang package which is automatically imported in the java program
//so we can use methods like sleep(),currentThread(),etc.. directly
package com.meera.classes;

public class MultiThread1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread t=Thread.currentThread(); //currentThread is static and public
		System.out.println("current thread: "+t);
		t.setName("threading"); 
		t.setPriority(9);//final and void
		System.out.println("new thread: "+t);
	//can use getName() to only get the name of thread
		try {
			for(int i=0;i<5;i++) {
				System.out.println(i);
				Thread.sleep(1000);//1000 milliseconds
				//sleep() is static method
				//sleep throws InterruptedException
				
			}
		}
			catch(InterruptedException e) {
				System.out.println("exception occurred ");
			}
		}
	}


