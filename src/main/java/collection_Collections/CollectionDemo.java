package collection_Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class CollectionDemo {

	public static void main(String[] args) {
		
		// Collection - Is a Interface
		
		
		// Collections - is a Utility Class and You cant create a Object because it having private constructor.
		// Collections - Having some static methods
		
		Collection<String>  collection = new ArrayList<>();
		
		collection.add("Mango");
		collection.add("Grapes");
		collection.add("Banana");
		collection.add("Apple");
		
		System.out.println("Maintain Insertion Order "+collection);
		
		List<String>fruits = new ArrayList<String>(collection);
		System.out.println(fruits);
		Collections.sort(fruits);
		System.out.println("Sorted List: "+fruits);
		
		System.out.println(Collections.min(fruits));
		System.out.println(Collections.max(fruits));
		Collections.reverse(fruits);
		System.out.println("Reversed List: "+fruits);

	}

}
