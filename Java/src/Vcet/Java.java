package Vcet;
import java.util.Scanner;
public class Java {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("1. Red Rose 30");
		System.out.println("2. Barbie Doll 200");
		System.out.println("3. Kinderjoy 50");
		System.out.println("4. Golden rose 40");
		System.out.println("5. Ring 30k");
		System.out.println("Enter your choice");
		int choice=sc.nextInt();
		switch(choice) {
		case 1: {
			System.out.println("Are you ABC gf");
			System.out.println("1.Yes");
			System.out.println("2.No");
			System.out.println("Enter the option");
			int opt=sc.nextInt();
			switch(opt) {
			case 1:{
				System.out.println("Enter the password");
				int pass=sc.nextInt();
				if(pass==143) {
					System.out.println("Payment done");
				}else {
					System.out.println("Wrong pass");
				}
				break;
			}
			
			case 2:{
			System.out.println("Red Rose price is 30rs");
			System.out.println("Enter the amount");
			int amount=sc.nextInt();
			if(amount>=30) {
				System.out.println("Payment done");
				System.out.println("Thankyou");
			}
			else {
				System.out.println("Enter the correct amount");
			}
			break;
		}
			
		}
		break;
	    }
		case 2: {
			System.out.println("Are you ABC gf");
			System.out.println("1.Yes");
			System.out.println("2.No");
			System.out.println("Enter the option");
			int opt=sc.nextInt();
			switch(opt) {
			case 1:{
				System.out.println("Enter the password");
				int pass=sc.nextInt();
				if(pass==143) {
					System.out.println("Payment done");
				}else {
					System.out.println("Wrong pass");
				}
				break;
			}
			
			case 2:{
			System.out.println("Barbie doll price is 30rs");
			System.out.println("Enter the amount");
			int amount=sc.nextInt();
			if(amount>=200) {
				System.out.println("Payment done");
				System.out.println("Thankyou");
			}
			else {
				System.out.println("Enter the correct amount");
			}
			break;
		}
			
		}
		break;
	    }
	    }
		sc.close();
	}
}
