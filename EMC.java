import java.util.*;
public class EMC{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the name : ");
        String n=sc.nextLine();
        System.out.print("enter the register number : ");
        int reg=sc.nextInt();
        System.out.print("enter the 5 subject marks : ");
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();
        int s4 = sc.nextInt();
        int s5 = sc.nextInt();


        int totalmarks = (s1+s2+s3+s4+s5);
        System.out.println(" ");
        System.out.println("Name of the student is : "+n);
        System.out.println("register number of the student is : "+reg);
        System.out.println("total mark of the student is : "+totalmarks);

        int average = totalmarks/5;

        System.out.println("average of the student is : "+average);

        if(average<35)
        {
            System.out.println("you need to improve");
        }
        else{
            System.out.println("you're good keep it up");
        }
    }
}