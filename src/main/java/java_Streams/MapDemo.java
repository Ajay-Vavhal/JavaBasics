package java_Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo {

	public static void main(String[] args) {
		List<String>nameList = new ArrayList<String>(Arrays.asList("Chris","Woaks","James","Cris","Micheal","Jose","Mich"));
		
		nameList.stream().map(a -> a.toUpperCase()).forEach(System.out::println);
		
		List<String>subStringList = nameList.stream().map(b-> b.substring(0, 3)).collect(Collectors.toList());
		System.out.println("SubString: "+subStringList);
		
		nameList.stream().map(c->c.indent(1)).forEach(System.out::println);
		
		List<String>concatList = nameList.stream().map(c->c.concat("_Concat")).collect(Collectors.toList());
		System.out.println(concatList);

		nameList.stream().distinct();
	}

}
