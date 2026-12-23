package java_Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FlatMapDemo {

	public static void main(String[] args) {
		List<String> nameList1 = new ArrayList<String>(
				Arrays.asList("Chris", "Woaks", "James", "Cris", "Micheal", "Jose", "Mich"));
		List<String> nameList2 = new ArrayList<String>(Arrays.asList("Ajay", "Suraj", "Mahesh"));
		List<String> nameList3 = new ArrayList<String>(Arrays.asList("Swapnil", "Sandesh", "Sujal", "Advik"));

		List<List<String>> namesList = new ArrayList<>(Arrays.asList(nameList1, nameList2, nameList3));
		
		namesList.stream().flatMap(a -> a.stream()).forEach(System.out::println);
		
		namesList.stream().flatMap(a -> a.stream().map(b->b.toUpperCase())).forEach(System.out::println);
		
		System.out.println(namesList.stream().flatMap(a -> a.stream()).count());
		
		namesList.stream().flatMap(c->c.stream().sorted()).forEach(System.out::println);
		
		namesList.stream().flatMap(c->c.stream()).forEach(System.out::println);
		
		
		

	}

}
