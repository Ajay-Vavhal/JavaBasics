package JavaCollection.Set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.jar.Attributes.Name;

public class SetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Hashset - It stores the unique value, it can not stores the duplicate value, but stores the Null value and It can not maintain the Insertion order.
		// LinkedHashSet - Maintain the insertion Order, Yuo can store Null value.
		// TreeSet - Treeset can't allow the null value and it's maintain sorted insertion order
		// ConcurrentHashMap - Thread Safe
		// It implements Set Interface
		// You cant retrieve directly, you have to Iterate Set
		

		// Initialization
		// Set<String> nameSet = new HashSet<>(Arrays.asList("Mich", "Cris", "Jonny",
		// "Daniel", "Martin"));
		//Set<String> nameSet = new HashSet<>();
		// Set<String> nameSet = new LinkedHashSet<String>();
		 Set<String> nameSet = new TreeSet<String>();

		// Insertion
		nameSet.add("Mich");
		nameSet.add("Cris");
		nameSet.add("Jonny");
		nameSet.add("Daniel");
		nameSet.add("Martin");

		// Retrieve element by element
		Iterator<String> iterator = nameSet.iterator();
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}

		// Length
		System.out.println("Set Size: " + nameSet.size());

		// is Empty
		System.out.println(nameSet.isEmpty());

		// Check Contains
		System.out.println(nameSet.contains("Mich"));
		System.out.println(nameSet.contains("Sam"));

		// Adding a Null value
		//nameSet.add(null);
		
		System.out.println(nameSet);

		// Remove the element
		System.out.println(nameSet.remove("Martin"));

		System.out.println(nameSet);

	}

}
