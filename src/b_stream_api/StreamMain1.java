package b_stream_api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamMain1 {
    public static void main(String[] args) {

        //create a list and filter even numbers

        List<Integer> list1 = List.of(2,4,50,21,22,67);
        List<Integer> list2 =  new ArrayList<>();
        list2.add(12);
        list2.add(24);
        list2.add(36);
        list2.add(48);
        list2.add(60);

        List<Integer> list3 = Arrays.asList(23, 56, 12, 677, 24);


        //list1
        //without stream
        List<Integer> listEven = new ArrayList<>();
        for (Integer i: list1){
            if (i % 2 == 0){
                listEven.add(i);
            }
        }

        System.out.println(list1);
        System.out.println(listEven);

        //using stream
        //Simple way to filter but lengthy code
        Stream<Integer> stream = list1.stream();
        List<Integer> newList = stream.filter(i -> i % 2 == 0).toList();
        System.out.println(newList);

        //Reduced code to filter
        List<Integer> filteredlist = list1.stream().filter(i -> i % 2 == 0).toList();
        System.out.println(filteredlist);

        //you can collect filtered elements into Collectors.toList() as below example
        //List<Integer> collectList = stream.filter(i -> i % 2 == 0).collect(Collectors.toList());

        List<Integer> biggerThanFifteen = list1.stream().filter(i -> i > 15).toList();
        System.out.println(biggerThanFifteen);
    }
}
