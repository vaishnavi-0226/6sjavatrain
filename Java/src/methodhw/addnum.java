package methodhw;

public class addnum {
	public static int add(int num) {
		int sum=0;
		while(num!=0) {
			int n=num%10;
			sum=sum+n;
			num=num/10;
		}
		return sum;
	}
	public static void main(String[] args) {
		int res=add(123);
		System.out.println(res);
	}
}
