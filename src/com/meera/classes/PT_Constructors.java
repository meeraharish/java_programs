//Constructors are methods which initialise the objects 
//it has same name as class name and has no return type
//it is called automatically when object is created
//Note :java doesnt have destructors ,they have garbage collectors which finds objects that are no longer referenced and frees their memory automatically

package com.meera.classes;
class Student1 {
	int age;
	String name;
	void StudentInfo() {
		System.out.println("name is "+this.name+" and age is "+this.age);
	}
	Student1(){ //default constructor
		System.out.println("default");
	}
	Student1(int a,String n){ //parameterised constructor 
		
		age=a;
		name=n;
	}
	Student1(Student1 s3){ //copy constructor
		this.age=s3.age;
		this.name=s3.name;
	}
	
}
public class PT_Constructors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student1 s1=new Student1();
		s1.age=12;
		s1.name="abc";
		s1.StudentInfo();
		Student1 s2=new Student1(13,"pqr");
		s2.StudentInfo();
		Student1 s4=new Student1(s2); //passing s2 (copy constructor)
		s4.StudentInfo();
		
	}

}
