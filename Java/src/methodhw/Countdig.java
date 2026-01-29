package methodhw;

public class Countdig {
	public static int check(int num) {
		int count=0;
		while(num!=0) {
			num=num/10;
			count++;
		}
		return count;
	}
	public static void main(String[] args) {
		int res=check(123);
		System.out.println(res);
	}
}
