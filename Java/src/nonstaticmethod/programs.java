package nonstaticmethod;

public class programs {
	public void alphabet() {
		for(int i=65;i<=122;i++) {
			char c=(char)i;
			System.out.println(i+"-"+c);
		}
		for(int i=48;i<=49;i++) {
			char in=(char)i;
			System.out.println(i+"-"+in);
		}
	}
	public static void main(String[] args) {
		programs p=new programs();
		p.alphabet();
	}
}
