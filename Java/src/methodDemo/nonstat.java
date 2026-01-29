package methodDemo;

public class nonstat {
	public int sum(int start,int end) {
		int evensum=0;
		int oddprod=1;
		for(int i=start;i<=end;i++) {
			if(i%2==0) 
				evensum+=i;
			else
				oddprod*=i;
			}
		return evensum+oddprod;
		}
	public static void main(String[] args) {
		nonstat ns=new nonstat();
		int res=ns.sum(10,20);
		System.out.println(res);
	}
}
