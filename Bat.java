package interfa;

public class Bat implements Animal,bird {
	public static void main(String[] args) {
		bird b = () -> System.out.println("Bird eats insect");
		b.eat(); // This will print: Bird eats insect;
		
		
	}

	@Override
	public void run() {
		System.out.println("Runn");
		
	}

	@Override
	public void eat() {
		// TODO Auto-generated method stub
		System.out.println("Eatting ");
	}

}
