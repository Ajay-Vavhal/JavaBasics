package JavaCollection.List;

import java.util.Arrays;
import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		
		// LinkedList - Each element  represents a node, and it's a set of Nods, first one is header. 
		// LinkedList - it stores the next memory address of next node and last one first one is Null
		// Types of LinkedList - Singly (Linear), Doubly, Circular and Doubly Circular Linked list
		
		// Initialization
		LinkedList<String> linkedList = new LinkedList<String>(Arrays.asList("John","Luke","Greek", "Fornce"));
		
	
		// Insertion
		//linkedList.set(1, "Mich"); // O(n) // it traverse from header till the index
		linkedList.addFirst("Sam"); //O(1)
		linkedList.addLast("Jose"); // O(1)
		
		// Retrieve
		System.out.println(linkedList.get(1)); // O(n)
		
		// Length of 
		System.out.println(linkedList.size());
	}
}
