import java.util.Scanner;
public class AtmSimulator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("========== WELCOME TO JAVA BANK ==========");
        System.out.println();
        System.out.println("1. Check Balance\n" + 
                        "2. Deposit Money\n" + 
                        "3. Withdraw Money");
        System.out.println();
        System.out.print("Enter your choice:");
        int choice=sc.nextInt();
        System.out.println();
        int balance=10000;
        if(choice==1){
            System.out.println("========== ACCOUNT BALANCE ==========");
            System.out.println();
            System.out.println("Your current balance is:"+balance);
            System.out.println();
            System.out.println("====================================");
        }else if(choice==2){
            System.out.println("Enter deposit amount:");
            int deposit=sc.nextInt();
            System.out.println();
            if (deposit > 0) {
                balance+=deposit;
                System.out.println("Deposit successful!");
                System.out.println();
                System.out.println("Your updated balance:"+balance);
            } else {
                System.out.println("Invalid deposit amount!");
            }
        }else if(choice==3){
            System.out.println("Enter withdrawal amount:");
            int withdraw=sc.nextInt();
            System.out.println();
            if (withdraw <= balance) {
                if(withdraw>0){
                    balance-=withdraw;
                    System.out.println("Withdrawal successful!");
                    System.out.println();
                    System.out.println("Your remaining balance:"+balance);
                }else{
                    System.out.println("Enter Valid Number!");
                }
            } else {
                System.out.println("Insufficient Balance!");
            }
        }else{
            System.out.println("Invalid choice! Please select 1, 2 or 3.");
        }
        sc.close();
    }
}
