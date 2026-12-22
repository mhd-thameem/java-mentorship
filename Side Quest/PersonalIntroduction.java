import java.util.Scanner;

class PersonalIntroduction{
    public static void main(String[] args){
        System.out.println("============================================");
        System.out.println("            WELCOME TO JAVA");
        System.out.println("============================================");
        System.out.println();
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();
        int age=sc.nextInt();
        sc.nextLine();
        String course=sc.nextLine();
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("Course:"+course);
        System.out.println();
        System.out.println("My goal is to become a Software Engineer.");
        System.out.println();
        System.out.println("============================================");
        System.out.println("            LET'S BEGIN");
        System.out.println("============================================");
        sc.close();
    }
}


