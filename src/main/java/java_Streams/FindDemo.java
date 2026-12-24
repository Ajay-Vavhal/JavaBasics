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
        //List<Integer> numbers = IntStream.range(1, 1000).boxed().toList();
        List<Integer> numbers = Arrays.asList(123,25,698,45,221,33,110);

        Optional<Integer> anyNumberUsingParallel = numbers.parallelStream().filter(a -> a > 99).findAny();
        System.out.println("Any number Using Parallel Stream: " + anyNumberUsingParallel.get());
        Optional<Integer> anyNumberUsingStream = numbers.stream().filter(a -> a > 99).findAny();
        System.out.println("Any number Using Stream: " + anyNumberUsingStream.get());

        Optional<Integer> firstNumber = numbers.stream().filter(b-> b%2 == 0).findFirst();
        System.out.println("First number: " + firstNumber.get());

        List<String> nameList = new ArrayList<>(Arrays.asList("Ajay", "Suraj", "Mahesh","Amit","Ankit","Aditya"));
        Optional<String> findName = nameList.stream().filter(c->c.startsWith("A")).findAny();
        System.out.println("find name: " + findName.get());

    }
}
