package object;

public class amazonenduser {
	String name;
	long phno;
	String email;
	String address;
	
	public static void main(String[] args) {
		amazonenduser user1=new amazonenduser();
		user1.name="vaishnavi";
		user1.phno=985325554;
		user1.email="vaishacharya07@gmail.com";
		user1.address="puttur";
		System.out.println("Enduser details");
		System.out.println("name: "+user1.name);
		System.out.println("phno: "+user1.phno);
		System.out.println("email: "+user1.email);
		System.out.println("address: "+user1.address);
		System.out.println("-------------------------");
		
		amazonenduser user2=new amazonenduser();
		user2.name="Ava";
		user2.phno=754665554;
		user2.email="ava07@gmail.com";
		user2.address="newyork";
		System.out.println("name: "+user2.name);
		System.out.println("phno: "+user2.phno);
		System.out.println("email: "+user2.email);
		System.out.println("address: "+user2.address);
		System.out.println("-------------------------");
		
		amazonenduser user3=new amazonenduser();
		user3.name="Alex";
		user3.phno=658665554;
		user3.email="alex6@gmail.com";
		user3.address="LA";
		System.out.println("name: "+user3.name);
		System.out.println("phno:" +user3.phno);
		System.out.println("email: "+user3.email);
		System.out.println("address: "+user3.address);
		System.out.println("-------------------------");
}
}
