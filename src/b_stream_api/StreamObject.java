package b_stream_api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamObject {
    public static void main(String[] args) {

        //1. create blank or empty stream
        Stream<Object> emptyStream = Stream.empty();

        //2. If you have any array, object, or collection you can create its stream easily
        String names[] = {"Jay", "Shiv", "Shakti", "Narayan", "Arjun"};
        Stream<String> stream1 = Stream.of(names);
        stream1.forEach(e->{
            System.out.println(e);

        });

        //3. create stream using builder pattern or method
        Stream<Object> streamBuilder = Stream.builder().build();

        //4. arrays can be used to create stream
        IntStream streamArrays = Arrays.stream(new int[]{2, 4, 6, 8, 0}); //used anonymous array here so its IntStream

        //5. call stream directly with List, Set, Collection objects
        ArrayList<Object> list2 = new ArrayList<>();
        list2.add(12);
        list2.add(24);
        list2.add(36);
        list2.add(48);
        list2.add(60);

        Stream<Object> stream2 = list2.stream(); //created stream of list2 first then perform operation
        stream2.forEach(e->{
            System.out.println(e);
        });


    }
}
