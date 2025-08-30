//example of method overloading
package com.meera.classes;
class cart{
	//float price;
	//String name;
	void item(String designer,float price) { //clothes
		 System.out.println("designer is "+designer);
		 System.out.println("price is "+price);
	}
	void item(int id,String bookname,float price) {
		System.out.println("id is "+id);
		System.out.println("name of book is "+bookname);
		System.out.println("price is "+price);
		
	}
	void item(String brand,String name,float price) {
		System.out.println("brand is  "+brand);
		System.out.println("name of electronic device is"+name);
		System.out.println("price is "+price);
	}
	
}
public class ShoppingCart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		cart obj1=new cart();
		obj1.item("Rolex","Watch",150000);
		obj1.item("Sabyasachi",12345);
		obj1.item(1234,"DS",1200);
	}

}
