package e_generic;

public class Example {
    public static void main(String[] args) {

        Box<String> box = new Box<String>("water");
        System.out.println(box.getValue());
        System.out.println(box.container.getClass().getName()); //get variable type like String

        Box<Integer> box1 = new Box<>(123);
        System.out.println(box1.getValue());
        System.out.println(box1.container.getClass().getName());
    }
}
