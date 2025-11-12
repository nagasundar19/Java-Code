import java.util.*;
public class hSetcheck {
    public static void main(String[] args){
        HashSet<Integer> num =new HashSet<Integer>();
        num.add(4);
        num.add(5);
        num.add(7);

        int i;
        for(i=0;i<=10;i++){
            if(num.contains(i)){
                System.out.println(i+" is found");
            }
            else{
                System.out.println(i+" is not found");
            }
        }
    }
    
}
