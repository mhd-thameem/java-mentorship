import java.util.Scanner;
public class AtmSim2 {
    static void checkBal(int balance){
        System.out.println("Remaining Balance:"+balance);
    }
    static int deposit(int balance,int amount){
        if(amount>0){
                        balance+=amount;
                    }else{
                        System.out.println("Deposit amount must be greater than zero.");
                    }
        return balance;
    }
    static int withdraw(int balance,int amount){
        if(amount<=balance && amount>0 && amount%100==0){
                        balance-=amount;
                    }else if(amount<0){
                        System.out.println("Withdraw amount must be greater than zero.!!!");
                    }else if(amount==0){
                        System.out.println("Withdraw can't be 0");
                    }else if(amount%100!=0){
                        System.out.println("Withdraw Should be Multiple of 100!!!");
                    }else{
                        System.out.println("Withdraw Can't be Greater Than Balance!!!");
                    }
            return balance;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int choice;
        int balance=10000;
        do{
            System.out.println("========== ATM ==========\n" + //
                        "1. Check Balance\n" + //
                        "2. Deposit\n" + //
                        "3. Withdraw\n" + //
                        "4. Exit");
            System.out.print("Enter Your Choice:");
            choice =sc.nextInt();
            switch(choice){
                case 1:
                    checkBal(balance);
                    break;
                case 2:
                    System.out.print("Enter the Amount to Deposit:");
                    int x =sc.nextInt();
                    balance=deposit(balance,x);
                    checkBal(balance);
                    break;
                case 3:
                    System.out.print("Enter the Amount to Withdraw:");
                    int withdraw =sc.nextInt();
                    balance=withdraw(balance,withdraw);
                    checkBal(balance);
                    break;
                case 4:
                    System.out.println("Thanks For Banking With Us🤩");
                    break;
                default:
                    System.out.println("Enter Valid Choice!");

            }
        }while(choice!=4);
        sc.close();
    }
}

