package Abstraction;

public class Cat extends Animal {
	
	public Cat() {
		hasSuperPower = true;
	}

	@Override
	public void name() {
		System.out.println("My Name is Cat...!");
		
	}

	@Override
	public void age() {
		System.out.println("My Age is 10 months..!");
		
	}

}
