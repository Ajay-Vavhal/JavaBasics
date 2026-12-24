package java_Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortedDemo {

    public static void main(String[] args) {
        System.out.println("SortedDemo");

        List<String> nameList = new ArrayList<String>(Arrays.asList("Chris","Woaks","James","Cris","Micheal","Jose","Mich"));
        List<String>sortedList= nameList.stream().sorted().toList();
        System.out.println("Sorted List: "+sortedList);

        List<String>reverseOrder = nameList.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println("Reverse Order: "+reverseOrder);

        List<Integer> number = Arrays.asList(88,21,44,56,78,32);
        List<Integer> sortedNumbers= number.stream().sorted().toList();
        System.out.println("Sorted Number: "+sortedNumbers);

        List<Integer> reverseNumber = number.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println("Reverse Number: "+reverseNumber);
    }
}
