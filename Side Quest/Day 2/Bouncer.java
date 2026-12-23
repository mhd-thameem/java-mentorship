import java.util.Scanner;
public class Bouncer {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Age:");
        int age=sc.nextInt();
        if(age>=18 && age<=60){
            System.out.println("Entry Allowed");
        }else{
            System.out.println("Entry Denied");
        }sc.close();
    }
}
