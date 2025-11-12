import java.util.*;
public class EMC2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String color = sc.nextLine();
        
       
        if(color.equals("red")){
            System.out.println("stop");
        }
        else if(color.equals("yellow")){
            System.out.println("be ready");
        }
        else if(color.equals("green")){
            System.out.println("go!!");
        }
        else{
            System.out.println("invalid color");
        }
}
}