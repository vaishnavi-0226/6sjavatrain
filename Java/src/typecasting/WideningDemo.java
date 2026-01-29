package typecasting;

public class WideningDemo {
	public static void main(String[] args) {
		
		byte byteData=123;
		int intData=byteData;
		
		System.out.println(intData);
		
		int i='a';
		System.out.println(i);
		
		char c='$';
		int a1=c;
		System.out.println(a1);
		
		//long l=1222225645;
		//int a3=l;  //CTE
	}
}
