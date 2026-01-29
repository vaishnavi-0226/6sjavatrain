package methodhw;

public class primeornot {
	public static String check(int num) {
		int count=0;
		for(int i=1;i<=num;i++) {
			if(num%i==0)
				count++;
		}
		return (count==2?"prime":"not prime");
	}
	public static void main(String[] args) {
		String res=check(13);
		System.out.println(res);
	}
}
