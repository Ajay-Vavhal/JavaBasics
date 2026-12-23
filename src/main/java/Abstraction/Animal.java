package Abstraction;

public abstract class Animal {
	
	public boolean hasSuperPower;
	protected Animal() {
		this.hasSuperPower = true;
		System.out.println("Has Super Power: "+hasSuperPower);
	}
	
	public abstract void name();
	
	public abstract void age();
	
	public static void sound() {
		System.out.println("Sound...!");
	}

}
