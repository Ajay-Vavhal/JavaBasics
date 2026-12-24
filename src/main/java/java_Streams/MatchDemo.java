package java_Streams;

import java.util.Arrays;
import java.util.List;

public class MatchDemo {

    //AnyMatch, AllMatch, NoneMatch

    public static void main(String[] args) {

        List<String>noOfPeople = Arrays.asList("One Men","One Girl","Two Women","Two Child","Three Boys");

        boolean isOneContains = noOfPeople.stream().anyMatch(n->n.contains("One"));
        System.out.println("AnyMatch: " + isOneContains);

        boolean isTwoContains = noOfPeople.stream().allMatch(m->m.contains("Two"));
        System.out.println("AllMatch: " + isTwoContains);

        boolean isThreeContains = noOfPeople.stream().noneMatch(p->p.contains("Four"));
        System.out.println("NoneMatch: " + isThreeContains);

        List<Integer>numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,0);

        boolean isEven = numbers.stream().anyMatch(n->n%2==0);
        System.out.println("Any even number: " + isEven);

        boolean isNegative = numbers.stream().noneMatch(m->m<0);
        System.out.println("No negative numbers: " + isNegative);
    }
}
