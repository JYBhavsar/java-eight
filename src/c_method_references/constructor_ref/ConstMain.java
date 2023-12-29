package c_method_references.constructor_ref;

public class ConstMain {
    public static void main(String[] args) {
        System.out.println("Learning Constructor Reference");

        //using lambda to call interface method
//        Provider provider = ()->{
//            return new Student();
//        };

        //using constructor reference as ClassName:new
        Provider provider = Student::new;

        Student student = provider.getStudent();
        student.display();

    }
}
