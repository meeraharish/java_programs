package com.meera.classes;
class stack{
	int[] stk=new int[10]; //max size of stack is 10
	int top;
	stack(){
		top=-1;
	}
	void push(int item) {
		if(top==9) {
			System.out.println("stack is full ");
			
		}
		else {
			stk[++top]=item;
		}
	}
	int pop() {
		if(top==-1) {
			System.out.println("stack underflow! ");
			return -1;
		}else {
			int item=stk[top];
			--top;
			return item;
		}
	}
	
}
public class StackClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		stack obj1=new stack(); //obj1 is a stack
		stack obj2=new stack();//obj2 is a stack
		for(int i=1;i<=10;i++) {
			obj1.push(i);
		}
		for(int i=10;i<20;i++)
		{
			obj2.push(i);
		}
		System.out.println("stack1 contains:");
		for(int i=0;i<10;i++) {
		System.out.println(obj1.pop());
		}
		System.out.println("stack2 contains:");
		for(int i=0;i<10;i++) {
		//System.out.println("stack2 contains:");
		System.out.println(obj2.pop());
		}
		
	}

}
