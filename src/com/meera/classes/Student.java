
package com.meera.classes;
class Department{
	private String collegeName;
	private String deptName;
	void setcollegeName(String collegeName) {
		this.collegeName=collegeName;
	}
	String getcollegeName() {
		return(collegeName);
	}
	void setdeptName(String deptName) {
		this.deptName=deptName;
	}
	String getdeptName() {
		return(deptName);
	}
}
class Stud extends Department{
	private String studName;
	private String studUsn;
	void setstudname(String studName) {
		this.studName=studName;
	}
	String getstudname() {
		return(studName);
	}
	void setstudUsn(String studUsn) {
		this.studUsn=studUsn;
	}
	String getUsn() {
		return(studUsn);
	}
	void checkcseNmit() {
		if(getdeptName()=="CSE" && getcollegeName()=="NMIT") { //from within class we can access private member
			System.out.println("student details are: ");
			String s=getcollegeName();
			String s1=getdeptName();
			String s2=getstudname();
			String s3=getUsn();
			System.out.println("college name is :"+s+"department:"+s1+"student name:"+s2+"usn: "+s3);
		}
		else{
			System.out.println("may not be nmit CSE student");
			
		}
	}
}
public class Student {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Department obj1=new Department();
		Stud obj2=new Stud();
		obj2.setcollegeName("NMIT");
		obj2.setdeptName("CSE");
		obj2.setstudname("ABC");
		obj2.setstudUsn("1nt23cs130");
		Stud obj3=new Stud();
		obj3.setcollegeName("VIT");
		obj3.setdeptName("CSE");
		obj3.setstudname("XYZ");
		obj3.setstudUsn("1VTCS123");
		obj2.checkcseNmit();
		obj3.checkcseNmit();
	}

}
