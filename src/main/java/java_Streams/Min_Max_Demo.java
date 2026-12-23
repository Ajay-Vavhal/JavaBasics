package java_Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Min_Max_Demo {

    // Distinct, Count, Limit, Min, Max, reduce, toArray
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(15, 21, 48, 77, 98, 32, 1, 56, 15, 48);

        // Distinct
        List<Integer> distinctList = numbers.stream().distinct().toList();
        numbers.stream().distinct().forEach(System.out::println);
        //System.out.println("Distinct List: "+distinctList);

        // Count
        long distinctCount = numbers.stream().distinct().count();
        numbers.stream().filter(a -> a % 2 == 0).forEach(x -> System.out.println("Even Numbers: " + x));
        System.out.println("Distinct Count: " + distinctCount);

        // Limit
        List<Integer> limitedList = numbers.stream().limit(5).toList();
        System.out.println("Limited List: " + limitedList);

        // Min
        Optional<Integer> minValue = numbers.stream().min((value1, value2) -> {
            return value1.compareTo(value2);
        });
        System.out.println("Minimum Value: " + minValue.get());


        // Max
        Optional<Integer> maxValue = numbers.stream().max((value1, value2) -> {
            return value1.compareTo(value2);
        });
        System.out.println("Maximum Value: " + maxValue.get());

        // Reduce
        Optional<Integer> sum = numbers.stream().reduce((identity, accumulator) -> {
            return identity + accumulator;
        });
        System.out.println("Sum: " + sum.get());

        // toArray
        Object[] numberArray= numbers.stream().toArray();
        System.out.println("Number Array: "+Arrays.toString(numberArray)+" and Length of Array: "+numberArray.length);
    }
}
