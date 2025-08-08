package mohan.java8;

public class AccountChild implements Account {

	@Override
	public int getBalance(int amount) {
		return 20;
	}
	
	public static void main(String[] args) {
		
		/*int sresponse = Account.getHike(100, 10);
		System.out.println("sresponse " + sresponse);
		float salary = new AccountChild().getSalary(100f);
		System.out.println("Salary : "+ salary);
		int bal = new AccountChild().getBalance(1000);
		System.out.println("bal : "+ bal);
		Account acc = new AccountChild();
		System.out.println(acc.getSalary(123f));*/
		
		Account a_c = a -> a * 2;
		
		int result = a_c.getBalance(200);
		
		System.out.println(result);
		
		float resultf = a_c.getSalary(220f);
		System.out.println(resultf);		
		
	}

}
