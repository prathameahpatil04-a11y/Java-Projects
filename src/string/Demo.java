package string;

import java.sql.SQLOutput;

public class Demo {
    public static void main(String[] args) {
        {
            String Demo = "code crafter";
            String first = "java";
            String second = "JAVA";

            System.out.println(Demo.substring(0, 4));
            System.out.println(Demo.toUpperCase());
            System.out.println(Demo.toLowerCase());

            String name = " Demo ";
            String name2 = "hello world";
            String name3 = "hallo world";
            System.out.println((name.trim()));
            System.out.println(first.equals(second));
            System.out.println(first.equalsIgnoreCase(second));
            System.out.println(name2.contains("hello"));
            System.out.println(name3.replace("a","e"));


        }
    }
}
