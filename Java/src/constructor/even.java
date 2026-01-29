package constructor;
import java.util.Scanner;
public class even {
	public int check(int start,int end,int password1,int username1) {
		int n;
		
		int sum=0;
		for(int i=start;i<=end;i++) {
			if(i%2==0) {
				n=i%10;
				sum=sum+n;
			}
		}
		
		if(password1==1234 && username1==123) {
		return sum;
	}
		else
			return -1;
	}
	public static even object() {
		 {
			return new even();
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int password=sc.nextInt();
		sc.nextLine();
		int username=sc.nextInt();
		int start=sc.nextInt();
		int end=sc.nextInt();
		int res=object().check(start, end,password,username);
		System.out.println(res);
	}
}
