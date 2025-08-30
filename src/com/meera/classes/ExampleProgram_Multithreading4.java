package com.meera.classes;
class Theater implements Runnable{
	Thread t;
	Theater(String ticket){
		t=new Thread(this,ticket);
		t.start();
	}
	public void run() {
		try{
			if(t.getName()=="ticketno") {
			for(int i=0;i<50;i++) {
			System.out.println("cut the ticket "+i);
			Thread.sleep(500);
			}
		}
		else if(t.getName()=="seatno") {
			for(int i=0;i<50;i++) {
			System.out.println("show your seat no "+i);
			Thread.sleep(500);
			}
		}
	}catch(Exception e) {
		System.out.println(t.getName()+"interrupted ");
	}
		System.out.println("exiting "+t.getName());
	}
}
public class ExampleProgram_Multithreading4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Theater t1=new Theater("ticketno");
		Theater t2=new Theater("seatno");
		try {
			t1.t.join();
			t2.t.join();
			System.out.println("exiting main thread ");
		}catch(Exception e) {
			System.out.println("main interrupted ");
		}

	}

}
