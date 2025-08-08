package mohan.java8;

import java.util.function.Supplier;

public class SupplierUtil {	
	
	public static void main(String[] args) {		
		Supplier<String> supplier = () -> {
			return "Mohan";
		};
		
		String s = supplier.get();
		System.out.println(s);
	}
}
