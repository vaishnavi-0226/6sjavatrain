package scanner;
import java.util.Scanner;
public class Demo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the string data");
		String stringData=sc.nextLine();
		
		System.out.println("Enter the boolean data");
		boolean booleanData=sc.nextBoolean();
		
		System.out.println("Enter the byte data");
		byte byteData=sc.nextByte();
		
		System.out.println("Enter the short data");
		short shortData=sc.nextShort();
		
		System.out.println("Enter the integer data");
		int intData=sc.nextInt();
		
		System.out.println("Enter the long data");
		long longData=sc.nextLong();
		
		System.out.println("Enter the float data");
		float floatData=sc.nextFloat();
		
		System.out.println("Enter the double data");
		double doubleData=sc.nextDouble();
		
		System.out.println("Enter the char data");
		char charData=sc.next().charAt(0);
		System.out.println(charData);
		
	}
}
