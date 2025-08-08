package mohan.java8;

public interface Account {
	
	public int getBalance(int amount);
	
	default float getSalary(float amount) {
		return amount;
	}
	
	static int getHike(int amount, int hike) {
		return amount * (hike/100);
	}

}
