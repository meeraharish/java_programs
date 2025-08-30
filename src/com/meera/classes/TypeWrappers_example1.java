/*Demonstrate the use of an  Boolean wrapper type object as control expression in the for, while  and do-while loop statements for the following task.
 * (i)for loop--to find sum of numbers from 1 to 100.
 * (ii) while loop -- to find sum of even numbers from 1 to 100.
   (iii) do while loop--the sum of numbers entered from the keyboard until a 0 is entered*/

package com.meera.classes;
import java.util.Scanner;
public class TypeWrappers_example1 {
	public static void main(String[] args) {
		//for loop 
		int i=1,sum=0;
		Boolean ob1=i<=100;
		
		for(;ob1;i++) {
			sum+=i;
			ob1=i<100;
		}
		System.out.println("sum= "+sum);
		//while loop
		i=1;
		sum=0;
		Boolean ob2=i<=100;
		while(ob2) {
			sum=sum+i;
			i=i+2;
			ob2=i<=100;
		}
		System.out.println("sum= "+sum);
		//do while 
		sum=0;
		Scanner value=new Scanner(System.in);
		Boolean ob3;
		do {
			System.out.println("enter value: ");
			int val=value.nextInt();
			sum=sum+val;
			ob3=val!=0;
		}while(ob3);
		System.out.println("sum= "+sum);
	}

}
