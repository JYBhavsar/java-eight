package a_lambda_function_interface;

@FunctionalInterface
public interface MyInter {
    //If you declare functional interface then it must has one abstract method
    public abstract void sayHello();
}

// create separate class and implements this interface
// anonymous class for implementing interface
// lambda expression