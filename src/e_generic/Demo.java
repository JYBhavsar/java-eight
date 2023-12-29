package e_generic;

import java.util.ArrayList;
import java.util.List;

public class Demo {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>(); //In this list you can add only String type value because its <String> generic
        list.add("Shiv");

        List anotherList = new ArrayList(); //this is non-generic so you can add anytype of elements
        anotherList.add("Shakti");
        anotherList.add(123);

        System.out.println(list);
        System.out.println(anotherList);

    }
}
