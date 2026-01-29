package problems;

import java.util.Scanner;

public class menu {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("1.Veg");
		System.out.println("2.Non Veg");
		System.out.println("Enter your choice");
		int choice=sc.nextInt();
		switch(choice) {
		case 1:{
			System.out.println("Veg Menu");
			System.out.println("1.North Indian Food");
			System.out.println("2.South Indian Food");
			System.out.println("3.French Food");
			System.out.println("Enter your prefered cuisine");
			int pref=sc.nextInt();
			switch(pref) {
			case 1:{	System.out.println("North Indian Veg Food Menu");
					System.out.println("1.Parota");
					System.out.println("2.Paneer");
					System.out.println("3.Rice");
					break;
			}
			case 2:{	System.out.println("South Indian Veg Food Menu");
					System.out.println("1.Idli");
					System.out.println("2.Dosa");
					break;
			}
			case 3:{	System.out.println("French Veg Food Menu");
			System.out.println("1.Brocolli salad");
			System.out.println("2.French toast");
			break;
	}
			
		}
		break;	
		}
		case 2:{
			System.out.println("Non Veg Menu");
			System.out.println("1.North Indian Food");
			System.out.println("2.South Indian Food");
			System.out.println("3.French Food");
			System.out.println("4.Japanese Food");
			System.out.println("Enter your prefered cuisine");
			int opt=sc.nextInt();
			switch(opt) {
			case 1:	{System.out.println("North Indian Non veg Food Menu");
					System.out.println("1.Chicken Curry");
					System.out.println("2.Prawns");
					System.out.println("3.Egg Biriyani");
					break;
			
			}
			case 2:	{System.out.println("South Indian Non veg Food Menu");
			System.out.println("1.Non veg full Meal");
			System.out.println("2.Uruwal");
			System.out.println("3.Fish fry");
			break;
	
	}
			case 3:	{System.out.println("French Non veg Food Menu");
			System.out.println("1.French fries");
			System.out.println("2.Egg toast");
			System.out.println("3.Chicken garlic bread toast");
			break;
	
	}
			case 4:	{System.out.println("Japanese Non veg Food Menu");
			System.out.println("1.Chicken ramen");
			System.out.println("2.Ckn burger");
			System.out.println("3.Ckn glass noodles");
			break;
	
	}

			}
		break;
		}

		}
		
		
		
		
		sc.close();
	}
}

