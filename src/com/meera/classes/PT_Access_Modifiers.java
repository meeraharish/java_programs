package com.meera.classes;
class Bank5{
	public String name; // public means variable can be accessed from anywhere 
	protected String email; //variable can be accessed from within the same class ,same package,subclass of another package \
	
	private String password; //can be accessed only within the same class
	//getters and setters
	public void setPassword(String password) {
		this.password=password;
	}
	public String getPassword() {
		return this.password;
	}
	
	
}
public class PT_Access_Modifiers {

	public static void main(String[] args) {
		Bank5 b1=new Bank5();
		b1.name="pqr"; 
		b1.email="pqr@gmail.com";
		b1.setPassword("abcd");
		System.out.println(b1.getPassword());
		
	}

}
