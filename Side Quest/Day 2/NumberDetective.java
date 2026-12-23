import java.util.Scanner;
public class NumberDetective {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("========== NUMBER DETECTIVE ==========");
        System.out.println();
        System.out.print("1. Start Game\n" + //
                        "2. Exit");
        System.out.println();
        System.out.print("Enter your choice:");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                int playAgain = 1;
                while(playAgain==1){
                    System.out.println("========== SELECT DIFFICULTY ==========");
                    System.out.println();
                    System.out.print("1. Easy (1-50)\n" + //
                                    "2. Hard (1-100)");
                    System.out.println();
                    System.out.print("Enter Difficulty:");
                    int difficulty=sc.nextInt();
                    int num;
                    switch(difficulty){
                        case 1:
                            num=(int)(Math.random()*50)+1;
                            break;
                        case 2:
                            num=(int)(Math.random()*100)+1;
                            break;
                        default:
                            System.out.println("Invalid difficulty!");
                            sc.close();
                            return;
                    }
                    int x,count=0;
                        do{
                            System.out.println("========== GUESS THE NUMBER ==========");
                            System.out.println();
                            System.out.print("Enter Your Number:");
                            x=sc.nextInt();
                            if(x<1||x>(difficulty==1?50:100)){
                                System.out.println("Invalid Number!");
                                continue;
                            }
                            count++;
                            if(x>num){
                                System.out.println("Too High! Try again.");
                            }else if(x<num){
                                System.out.println("Too Low! Try again.");
                            }else{
                                System.out.println("Congratulations! Correct guess!!");
                                System.out.println("Total attempts: " + count);
                            }
                        }while(num!=x);
                    int n;
                    do{
                        System.out.println("1. play Again\n" + //
                                    "2. Exit");
                        System.out.print("Enter choice: ");
                        n=sc.nextInt();
                        if(n==2){
                            playAgain=2;
                            System.out.println("Thanks for playing!");
                        }else if(n!=1){
                            System.out.println("Invalid choice!");
                        }
                    }while(n!=1 && n!=2);
                }
                break;
            case 2:
                System.out.println("Thanks for playing!");
                break;
            default:
                System.out.println("Invalid choice!");
        }
        sc.close();
    }
    
}
