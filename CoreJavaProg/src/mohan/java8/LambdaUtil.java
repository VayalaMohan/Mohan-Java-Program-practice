package mohan.java8;

public class LambdaUtil {
	
	public static void main(String[] args) {		
		Account t = a -> a * 100;
		int result = t.getBalance(100);
		System.out.println(result);
	}
	

}
