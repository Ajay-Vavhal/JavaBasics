package TestDemoProject.TestDemoProject;

import java.awt.geom.QuadCurve2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
       int [] array = {1,2,3,4,5,1};
       int [] arraySize = new int[4];
       String [] strings = new String[5];
       LinkedHashSet<Integer> set = new LinkedHashSet<>();
       for(int i = 0; i<array.length; i++) {
    	   set.add(array[i]);
       }
       System.out.println("Set: "+set);
       
       ArrayList<String>arrayList = new ArrayList<>();
       arrayList.add("test1");
       arrayList.add("test2");
       arrayList.add("test3");
       arrayList.add("test4");
       arrayList.add("test5");
       System.out.println(arrayList);
       arrayList.set(0,"test 0");
       arrayList.set(4,"test 6");
       System.out.println(arrayList);
       Map<String, Integer> map = new HashMap<>();
       ArrayList<String> list = new ArrayList<>();
       LinkedList<String> likedList = new LinkedList<>();
       likedList.add("test1");
       likedList.add("test2");
       likedList.add("test3");
       likedList.add("test4");
       likedList.add("test5");
       System.out.println(likedList);
       likedList.addFirst("test 0");
       likedList.addLast("test 6");
       System.out.println(likedList);
       HashSet<String> hashSet = new HashSet<>();
       }
}
