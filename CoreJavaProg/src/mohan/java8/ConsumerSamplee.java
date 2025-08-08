package mohan.java8;

import java.util.function.Consumer;

public class ConsumerSamplee {
	
	public static void main(String[] args) {
		
		Consumer<String> con = (c) -> {
			System.out.println(c);
		};
		
		con.accept("Mohan");
		con.accept("vayala");
		
	}

}
