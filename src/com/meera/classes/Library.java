package com.meera.classes;
class book{
	int id;
	String title;
	String author;
	int publicationYear;
	book(int id,String title,String author,int publicationYear){
		this.id=id;
		this.title=title;
		this.author=author;
		this.publicationYear=publicationYear;
	}
	void display() {
		System.out.println("id is "+id);
		System.out.println("title is "+title);
		System.out.println("author is "+author);
		System.out.println("year of publication is  "+publicationYear);
		
	}
}

public class Library {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		book b=new book(1234,"DATA STRUCTURES","BALAGURU",2015);
		b.display();

	}

}
