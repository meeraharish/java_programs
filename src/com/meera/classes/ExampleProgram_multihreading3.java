/*Write a java program to spawn 2 threads from main. 
 * One thread generates prime numbers from 1 to 50 and finds sum. 
 * Other thread generates Fibonacci series numbers from 1 to 50 and 
 * finds sum. Set the priority of Prime and Fibonacci threads to 10 
 * and 2 respectively.  
 */
 package com.meera.classes;
 class Prime implements Runnable{
	 Thread t;
	 Prime(){
		 t=new Thread(this,"Prime thread");
		 t.setPriority(9);
		 t.start();
	 }
	 public void run() {
		 int sum=0,flag;
		 for(int i=1;i<=50;i++) {
			 flag=0;
			 if(i>1) {
			 for(int j=2;j<=i/2;j++) {
				 if(i%j==0) {
					 flag=1;
					 break;
				 }
				 
			 }
			 if(flag==0) {
				 System.out.println("prime : "+i);
				 sum=sum+i;
			 }
			 }
			 
		 }
		 System.out.println("sum= "+sum);
		 
		 
	 }
 }
class Fibonacci implements Runnable{
	Thread t;
	Fibonacci(){
		t=new Thread(this,"fib thread");
		//t.setPriority(2);
		t.start();
	}
	public void run() {
		
		int a=1;
		int b=1;
		int c=0;
		int i=2;
		int sum=2;
		System.out.println(a);
		System.out.println(b);
		while(i<50) {
			
			c=a+b;
			sum=sum+c;
			System.out.println("fib thread "+c);
			
			a=b;
			b=c;
			i++;
			
		}
		System.out.println("fib sum ="+sum);
	}
}
public class ExampleProgram_multihreading3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Prime ob1=new Prime();
		System.out.println("prime: "+ob1.t);
		Fibonacci ob2=new Fibonacci();
		System.out.println("fib: "+ob2.t);
	}

}
