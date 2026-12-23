package Interface;

public interface Animal {
	
	void name();
	
	void age();

	default void information() {
		this.name();
		System.out.println("This is a Interface...!!");
	}

}
