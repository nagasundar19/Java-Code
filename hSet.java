import java.util.*;
public class hSet{
    public static void main(String[] args) {
        HashSet<String> name= new HashSet<String>();
        name.add("volvo");
        name.add("carens");
        name.add("city");
        name.add("polo GT");
        name.add("amaze");
        name.add("crysta");
        for (String i : name){
            System.out.println(i);
        }
        System.out.println(name.contains("bmw"));
        name.remove("volvo");
        for (String i : name){
            System.out.println(i);
        }
        System.out.println((name.size()));
    }
}