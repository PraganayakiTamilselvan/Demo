package interfa;

public class ICIC implements loan{

	@Override
	public void interestRate(int amt) {
		double interest = amt * 0.10;
		System.out.println("ICIC amount interest  :"+interest);		
	}

}
