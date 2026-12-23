package JavaCollection.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.*;

public class ListDemo {

	public static void main(String[] args) {

		// ArrayList implements List Interface
		// List Extends SequenceCollection < Collection

		// ArrayList - It stores the contiguous memory

		// Initialization
		// List<String> words = Arrays.asList("test","demo", "list", "arrays"); // it's a fixed size - Mutable for set, not for add function
		 List<String> words = new ArrayList<>(Arrays.asList("test","demo", "list","arrays")); // you can modified the list - fully mutable (add,set,remove)
		// List<String> words = List.of("test","demo", "list", "arrays"); // immutable
		// list

		// Insertion
		words.set(3, "arrayList");
		words.add(4, "arrays");
		System.out.println(words);

		// Retrieve
		System.out.println(words.get(1));
		System.out.println(words.getFirst());
		System.out.println(words.getLast());

		// List Size
		System.out.println(words.size());

		// Retrieve the index of Value from list
		System.out.println(words.indexOf("list"));

		// Remove element
		System.out.println(words.remove(3));

		// Check Empty List
		System.out.println(words.isEmpty());
	}
}