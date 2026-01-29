package constructor;
import java.util.Scanner;
public class phone {
	String name;
	long price;
	String color;
	String battery;
	phone(String name,long price, String color, String battery ){
		this.name=name;
		this.price=price;
		this.color=color;
		this.battery=battery;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name");
		String name=sc.nextLine();
		System.out.println("Enter price");
		long price=sc.nextLong();
		sc.nextLine();
		System.out.println("Enter color");
		String color=sc.nextLine();
		System.out.println("Enter battery");
		String battery=sc.nextLine();
		phone ph=new phone(name,price,color,battery);
		System.out.println(ph.name);
		System.out.println(ph.price);
		System.out.println(ph.color);
		System.out.println(ph.battery);
	}
}
