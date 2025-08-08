package mohan.vayala.hk;

import java.util.Scanner;

public class IOUtil {

	public static void main(String[] args) {
    	Scanner scan = new Scanner(System.in);
        while(scan.hasNextLine()) {
             int a = scan.nextInt();
             System.out.println(a);
        }
    }
}
