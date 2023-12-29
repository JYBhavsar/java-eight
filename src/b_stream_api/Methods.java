package b_stream_api;

import java.util.Comparator;
import java.util.List;

public class Methods {
    public static void main(String[] args) {

        //filter takes Predicate. Predicate means boolean value function
        List<String> names = List.of("Jay", "Shiv", "Shakti", "Narayan", "Arjun");
        List<String> newNames = names.stream().filter(e -> e.startsWith("S")).toList(); //filter names starts with "S"
        System.out.println(newNames);

        //map returns value or element
        List<Integer> numbers = List.of(2, 3, 9, 8, 5, 7);
        List<Integer> newNumbers = numbers.stream().map(i -> i * i).toList();
        System.out.println(newNumbers);

        //forEach pickup elements one by one from stream
        //forEach pickup if name contains "A" in it then System.out::println print it directly
        names.stream().filter(e->e.toLowerCase().contains("a")).forEach(System.out::println);

        //sorted
        numbers.stream().sorted().forEach(System.out::println);

        //comparator example to find min and max value from list
        Integer minNumber = numbers.stream().min((a, b) -> a.compareTo(b)).get();
        System.out.println("Min:"+ minNumber);

        Integer maxNumber = numbers.stream().max((a, b) -> a.compareTo(b)).get();
        System.out.println("Max:"+ maxNumber);

        //use of sorted and comparator together
        //sort number and get in reverse order
        numbers.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        //sort by even and odd numbers, even first and odd second
        //here modulo operator give even number 0 and odd number 1
        numbers.stream().sorted((a,b)-> (a%2) - (b%2)).forEach(System.out::println);

        //sort as absolute value. absolute value is distance of value from zero
        numbers.stream().sorted(Comparator.comparing(Math::abs)).forEach(System.out::println);




    }
}
