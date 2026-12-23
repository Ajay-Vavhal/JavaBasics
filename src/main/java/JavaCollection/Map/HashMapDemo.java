package JavaCollection.Map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {
		
		// HashMap: It stores the value in key value pair
		// Hashmap implements Map Interface
		// Hashmap - Not maintains the Insertion Order
		// LinkedHashMap - Maintains the insertaion order
		
		// Initialization
	//	Map<Integer, String> mapDemo = new HashMap<>();
		LinkedHashMap<Integer, String> mapDemo = new LinkedHashMap<Integer, String>();

		// Insertion
		mapDemo.put(1, "Jose");
		mapDemo.put(2, "Mich");
		mapDemo.put(3, "Luke");
		mapDemo.put(4, "Harry");
		mapDemo.put(5, "Cris");

		// Retrieve
		System.out.println(mapDemo.get(5));

		// Iterate
		for (Entry<Integer, String> map : mapDemo.entrySet()) {
			System.out.println(map.getKey());
			System.out.println(map.getValue());
		}
		
		// Replace 
		mapDemo.replace(4, "Denny");

		// Insert Null Key
		mapDemo.put(null, "Henry");
		mapDemo.put(null, "Jimmy"); // overwrite the previous value
		mapDemo.put(6, null);
		mapDemo.putFirst(7, "Sam");
		mapDemo.putLast(8, "Andrew");
		
		// Count
		System.out.println("Map Size: "+mapDemo.size());

		System.out.println(mapDemo);

	}

}
