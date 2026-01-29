package methodhw;

public class upper {
	public static String letter(char ch) {
		if(ch>=65 && ch<=90) {
			return "upper";		
		}
		else if(ch>=97 && ch<=122) {
			return "lower";
		}
		else
			return "special character";
	}
	public static void main(String[] args) {
		String res=letter('a');
		System.out.println(res);
	}
}
