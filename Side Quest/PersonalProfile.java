import java.util.Scanner;
public class PersonalProfile {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("======== PERSONAL PROFILE ==========");
        System.out.println();
        System.out.print("Enter Your Name:");
        String name=sc.nextLine();
        System.out.print("Enter Your Age:");
        int age=sc.nextInt();
        System.out.print("Enter Your Height:");
        double height=sc.nextDouble();
        System.out.print("Enter Your Weight:");
        double weight=sc.nextDouble();
        System.out.print("Enter Your Initial:");
        char initial=sc.next().charAt(0);
        System.out.print("Are You a Student?");
        boolean isStudent=sc.nextBoolean();
        System.out.println();
        System.out.println("======== Your PROFILE ==========");
        System.out.println();
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("Height:"+height+" m");
        System.out.println("Weight:"+weight+" kg");
        System.out.println("Initial:"+initial);
        System.out.println("Student:"+isStudent);
        System.out.println();
        System.out.println("=====================================");
        sc.close();
    }
}
