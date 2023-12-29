package d_optional_class;

import java.util.Optional;

public class OptionalExample {

    public static Optional<String> getName(){
        String name = "Jay";
        return Optional.ofNullable(name);
    }

    public static void main(String[] args) {

        String str = "Java is good";

        //Check generic way with conditions
//        if (str == null){
//            System.out.println("this is null object");
//        }else{
//            System.out.println(str.length());
//        }
        //with Optional class use
        Optional<String> optional = Optional.ofNullable(str);
        System.out.println(optional.isPresent());                                   //Check if present then return True or False
//        System.out.println(optional.get());                                         //if value is not present then it will give error
        System.out.println(optional.orElse("No value is in this object"));    //if value is present then return value else other message

        Optional<String> nameOptional = getName();
        System.out.println(nameOptional.orElse("Name is not present"));

    }
}
