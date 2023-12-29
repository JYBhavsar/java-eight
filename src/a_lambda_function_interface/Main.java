package a_lambda_function_interface;

public class Main {
    public static void main(String[] args){
        System.out.println("My System starts..");

//        MyInter myInter = new MyInterImpl();
//        myInter.sayHello();

//        MyInter i = new MyInter() {
//            @Override
//            public void sayHello() {
//                System.out.println("this is first anonymous class");
//            }
//        };
//
//        i.sayHello();
//
//        MyInter i2 = new MyInter() {
//            @Override
//            public void sayHello() {
//                System.out.println("this is second anonymous class");
//            }
//        };
//
//        i2.sayHello();


        //using our interface with the help of lambda
        MyInter i = ()-> System.out.println("This is first time using lambda functional interface");

        i.sayHello();


        // sum using interface method and lambda function
        SumInter sumInter = (a, b)-> a + b;

        System.out.println(sumInter.sum(3,5));
        System.out.println(sumInter.sum(4,7));


        // get string length using lambda function and functional interface
        LengthInter lengthInter = str -> str.length();

        System.out.println("Length of string is:"+lengthInter.getLength("Jay"));
    }
}