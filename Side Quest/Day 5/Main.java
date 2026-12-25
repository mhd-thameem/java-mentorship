import java.util.Scanner;
class BankAccount {
    private String accountHolder;
    private int balance;
    BankAccount(String accountHolder,int balance){
        this.accountHolder=accountHolder;
        this.balance=balance;
    }
    void displayDetails(){
        System.out.println("Account Holder Name:"+this.getName()+" Balance:"+this.getBalance());
    }
    void deposit(int amount){
        if(amount>0){
            this.balance+=amount;
            System.out.println("Deposit Successful");
            System.out.println("Updated Balance:"+getBalance());
        }else{
            System.out.println("Deposit Amount must be greater Than Zero!");
        }
    }
    void withdraw(int amount){
        if(amount>0 && amount%100==0 && amount<=this.balance){
            this.balance-=amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Updated Balance:"+getBalance());
        }else if(amount<=0){
            System.out.println("Amount Should be Positive");
        }else if(amount%100!=0 ){
            System.out.println("Amount Should be Multiple of 100");
        }else{
            System.out.println("Amount Should Not Exceed Balance");
        }
    }int getBalance() {
        return balance;
    }
    String getName(){
        return accountHolder;
    }
}
class Main{
    public static void main(String[] args){
        BankAccount a1=new BankAccount("Azeem",30000);
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
            System.out.println("1. Check Balance\n2. Deposit\n3. Withdraw\n4. Account Details\n5. Exit");
        System.out.print("Enter Your Choice:");
        choice = sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("You Remaining Balance:"+a1.getBalance());
                break;
            case 2:
                System.out.print("Enter the Amount to Deposit:");
                int x =sc.nextInt();
                a1.deposit(x);
                break;
            case 3:
                System.out.print("Enter the Amount to Withdraw:");
                int withdraw =sc.nextInt();
                a1.withdraw(withdraw);
                break;
            case 4:
                a1.displayDetails();
                break;
            case 5:
                System.out.println("Thank You for Using ATM");
                break;
            default:
                System.out.println("Enter Valid Choice");
                break;
        }
        }while(choice!=5);
        sc.close();
    }
}
