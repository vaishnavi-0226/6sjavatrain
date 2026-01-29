package typecasting;

public class Narrowingdemo {
	public static void main(String[] args) {
		
		long l=4754564;
		int i=(int)l;
		System.out.println(i);
		
		int a1=123;
		char c=(char)a1;
		System.out.println(c);
		
		double d=62.2554;
		int a2=(int)d;
		System.out.println(a2+"%");
	}
}
