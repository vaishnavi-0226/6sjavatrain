package methodDemo;

public class posneg {
	public static String num(int a) {
		if(a>=0)
			return "Positive";
		else
			return "Negative";
	}
	public static void main(String[] args) {
		String res=num(10);
		System.out.println(res);
	}
}
