package methodDemo;

import java.util.Scanner;

public class methodrange {
	public static void range(int a,int b) {
		for(int i=a;i<=b;i++) {
			System.out.println(i+" ");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int start=sc.nextInt();
		int end=sc.nextInt();
		range(start,end);
	}
}
