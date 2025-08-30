/*Demonstrate the processes of  auto-boxing and 
auto-unboxing of char and Character types for  the switch statement in a simple calculator 
problem*/

package com.meera.classes;
import java.util.Scanner;
public class TypeWrappers_ex2 {
	public static void main(String[] args) {
		Character ch;
		int n1,n2;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n1 and n2: ");
		n1=sc.nextInt();
		n2=sc.nextInt();
		System.out.println("enter operator: ");
		ch=sc.next().charAt(0);//sc.next accepts string input and charAt(0) converts string ""to ''
		
			switch(ch) {
		
		case '+':
			System.out.println("sum= "+(n1+n2));
			break;
		case '-':
			System.out.println("diff= "+(n1-n2));
			break;
		case '*':
			System.out.println("mul= "+(n1*n2));
			break;
		case '/':
			System.out.println("quotient= "+(n1/n2));
			break;
		default:
			System.out.println("invalid operator");
		}
	
	}
}
