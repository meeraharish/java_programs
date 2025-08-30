package com.meera.classes;
import java.util.Random;
class Exthread implements Runnable{
	Thread t;
	Exthread(String name){
		t=new Thread(this,name);
		System.out.println("thread "+t.getName()+": "+t);
		t.start();
	}
	public void run() {
		Random random=new Random();
		while(true) {
		try {
			
			int x=random.nextInt(100);
			System.out.println("number generated= "+x);
			Thread.sleep(1000);
			
		}catch(InterruptedException e) {
			System.out.println("exthread interrupted");
		}
	}
	}
}
	
class Eventhread implements Runnable{
	Thread t;
	Eventhread(String name){
		t=new Thread(this,name);
		System.out.println("thread "+t.getName()+":"+t);
		t.start();
	}
	public void run() {
		Random random=new Random();
		while(true) {
		int x=random.nextInt(100);
		if(x%2==0) {
			System.out.println("square of "+x+"is "+x*x);
		}
		try {
			Thread.sleep(1000);
		}catch(Exception e) {
			System.out.println("eventhread interrupted ");
		}
		}
	}
}
class Oddthread implements Runnable{
	Thread t;
	Oddthread(String name){
		t=new Thread(this,name);
		System.out.println("thread "+t.getName()+":"+t);
		t.start();
	}
	public void run() {
		Random random=new Random();
		while(true) {
		int x=random.nextInt(100);
		if(x%2!=0) {
			System.out.println("cube of "+x+"is "+x*x*x);
		}
		try {
			Thread.sleep(1000);
		}catch(Exception e) {
			System.out.println("oddthread interrupted ");
		}
		}
	}
}

public class LabProgram6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Exthread("demo thread");
		new Oddthread("odd thread");
		new Eventhread("even thread");
		
		try {
			Thread.sleep(5000);
		}
		catch(Exception e) {
			
		}
		
	}

}
