package java_Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

public class FindDemo {

    //FindFirst, FindAny
    public static void main(String[] args) {
        System.out.println("FindDemo");
        List<Integer> numbers = IntStream.range(1, 1000).boxed().toList();

        Optional<Integer> anyNumber = numbers.stream().filter(a -> a > 99).findAny();
        System.out.println("Any number: " + anyNumber.get());

        Optional<Integer> firstNumber = numbers.stream().filter(b-> b%2 == 0).findFirst();
        System.out.println("First number: " + firstNumber.get());

        List<String> nameList = new ArrayList<String>(Arrays.asList("Ajay", "Suraj", "Mahesh","Amit","Ankit","Aditya"));
        Optional<String> findName = nameList.stream().filter(c->c.startsWith("A")).findAny();
        System.out.println("find name: " + findName.get());

    }
}
