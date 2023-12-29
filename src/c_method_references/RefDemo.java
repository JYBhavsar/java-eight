package c_method_references;

public class RefDemo {
    public static void main(String[] args) {
        System.out.println("Learning Method Reference");

        //provide implementation of WorkInterface
//        WorkInterface workInterface = ()-> {
//            System.out.println("This is do task method");
//        };
//        workInterface.doTask();

        //Static method reference as ClassName::methodName
        WorkInterface workInter = Stuff::doStuff; //Declare directly after :: if method(doStuff) is static method
        workInter.doTask();

        Runnable runnable = Stuff::threadTask; //Declare directly after :: if method(doStuff) is static method
        Thread d = new Thread(runnable);
        d.start();

        //referring non-static or Instance method as Object::methodName
        Stuff obj = new Stuff(); //Create object of class in which method is stored
        Runnable runnable1 = obj::printNumber;
        Thread d1 = new Thread(runnable1);
        d1.start();
    }
}
