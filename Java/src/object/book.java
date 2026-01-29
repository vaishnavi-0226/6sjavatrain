package object;

public class book {
	String name;
	String author;
	String authoremail;
	String genre;
	int pages;
	int price;
	int year;
	public static void main(String[] args) {
		book b1=new book();
		b1.name="Twisted love";
		b1.author="Ana huang";
		b1.authoremail="anahyang@gmail.com";
		b1.genre="fiction";
		b1.pages=370;
		b1.price=500;
		b1.year=2021;
		System.out.println("name: "+b1.name);
		System.out.println("author: "+b1.author);
		System.out.println("author email: "+b1.authoremail);
		System.out.println("genre: "+b1.genre);
		System.out.println("pages: "+b1.pages);
		System.out.println("price: "+b1.price);
		System.out.println("Published year: "+b1.year);
		System.out.println("-------------------------");
		
		book b2=new book();
		b2.name="Spanish love deception";
		b2.author="Ali hazelwood";
		b2.authoremail="alihazelwood@gmail.com";
		b2.genre="romcom";
		b2.pages=290;
		b2.price=400;
		b2.year=2022;
		System.out.println("name: "+b2.name);
		System.out.println("author: "+b2.author);
		System.out.println("author email: "+b2.authoremail);
		System.out.println("genre: "+b2.genre);
		System.out.println("pages: "+b2.pages);
		System.out.println("price: "+b2.price);
		System.out.println("Published year: "+b2.year);
		System.out.println("-------------------------");
		
		book b3=new book();
		b3.name="Shatter me";
		b3.author="Tahereh Mafi";
		b3.authoremail="taherehmafi@gmail.com";
		b3.genre="action";
		b3.pages=486;
		b3.price=450;
		b3.year=2024;
		System.out.println("name: "+b3.name);
		System.out.println("author: "+b3.author);
		System.out.println("author email: "+b3.authoremail);
		System.out.println("genre: "+b3.genre);
		System.out.println("pages: "+b3.pages);
		System.out.println("price: "+b3.price);
		System.out.println("Published year: "+b3.year);
	}
}
