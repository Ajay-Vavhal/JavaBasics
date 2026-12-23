package java_Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Non-Terminal Operations (Method): Filter, Map, FlatMap, Distinct, Limit
// Terminal Operations (Method): ForEach, Collect, Reduce, Count, Min, Max, toArray

public class FilterDemo {
	 String name;
	 double amount;
	 int id;
	 public FilterDemo(int id, String name, double amount) {
		 this.id = id;
		 this.name = name;
		 this.amount = amount;
	}
	

	public static void main(String[] args) {
		List<String>nameList = new ArrayList<String>(Arrays.asList("Chris","Woaks","James","Cris","Micheal","Jose","Mich"));
		
		List<String>outputList = new ArrayList<String>();
		
		nameList.stream().filter(p->p.startsWith("C")).forEach(System.out::println);
		nameList.stream().filter(p->p.endsWith("h")).forEach(p -> System.out.println(p));
		outputList= nameList.stream().filter(p->p.length()>5).collect(Collectors.toList());
		System.out.println(outputList);
		
		List<FilterDemo> productList = new ArrayList<>();
		productList.add(new FilterDemo(1,"Samsung", 77000));
		productList.add(new FilterDemo(2,"Google", 100000));
		productList.add(new FilterDemo(3,"Apple", 150000));
		
		productList.stream().filter(p->p.amount>100000).forEach(p->System.out.println("Product Amount "+p.amount+" and Product Name "+p.name));
		
		
	}
}
