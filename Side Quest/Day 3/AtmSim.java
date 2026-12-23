import java.util.Scanner;
public class AtmSim {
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
                    System.out.println("Remaining Balance:"+balance);
                    break;
                case 2:
                    System.out.print("Enter the Amount to Deposit:");
                    int deposit =sc.nextInt();
                    if(deposit>0){
                        balance+=deposit;
                        System.out.println("Remaining Balance:"+balance);
                    }else{
                        System.out.println("Deposit Can't be Negative!!!");
                    }
                    break;
                case 3:
                    System.out.print("Enter the Amount to Withdraw:");
                    int withdraw =sc.nextInt();
                    if(withdraw<=balance && withdraw>0 && withdraw%100==0){
                        balance-=withdraw;
                        System.out.println("Remaining Balance:"+balance);
                    }else if(withdraw<0){
                        System.out.println("Deposit amount must be greater than zero.!!!");
                    }else if(withdraw%100!=0){
                        System.out.println("Withdraw Should be Multiple of 100!!!");
                    }else if(withdraw==0){
                        System.out.println("Withdraw can't be 0");
                    }else{
                        System.out.println("Withdraw Can't be Greater Than Balance!!!");
                    }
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
