package methodDemo;
import java.util.Scanner;
public class letter {
	public static String letter(String name) {
		return "I will marry "+name;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name");
		String name=sc.nextLine();
		String res=letter(name);
		System.out.println(res);
	}
}
