import java.util.Scanner;
import java.util.ArrayList;
class BankAccount {
    private String accountHolder;
    private int balance;
    BankAccount(String accountHolder,int balance){
        this.accountHolder=accountHolder;
        this.balance=balance;
    }
    private final ArrayList<String>transactions=new ArrayList<>();
    void displayDetails(){
        System.out.println("Account Holder Name:"+this.getName()+" Balance:"+this.getBalance());
    }
    void deposit(int amount){
        if(amount>0){
            this.balance+=amount;
            System.out.println("Deposit Successful");
            this.transactions.add("Deposited:"+amount);
            System.out.println("Updated Balance:"+getBalance());
        }else{
            System.out.println("Deposit Amount must be greater Than Zero!");
        }
    }
    void withdraw(int amount){
        if(amount>0 && amount%100==0 && amount<=this.balance){
            this.balance-=amount;
            System.out.println("Withdrawal Successful");
            this.transactions.add("Withdrawn:"+amount);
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
    void displayHistory(){
        if(transactions.size()==0){
            System.out.println("No transactions yet.");
        }else{
            for(String s:transactions){
                System.out.println(s);
            }
        }
    }
}
class Account{
    public static void main(String[] args){
        BankAccount[] accounts = new BankAccount[3];
        accounts[0]=new BankAccount("Azeem",30000);
        accounts[1]=new BankAccount("Kareem",15000);
        accounts[2]=new BankAccount("Rahim",8000);
        Scanner sc=new Scanner(System.in);
        int choice1,choice2 = 0;
        do{
            System.out.println("========== ATM SYSTEM ==========");
            System.out.println("1. Select Account\n2. Display All Accounts\n3.Search Account\n4. Exit");
            System.out.print("Enter Your Choice:");
            choice1 = sc.nextInt();
            sc.nextLine();
            BankAccount a = null;
            int ch;
            switch(choice1){
                case 1:
                    System.out.println("Select Account:\n1. Azeem\n2. Kareem\n3. Rahim");
                    ch=sc.nextInt();
                    sc.nextLine();
                    if(ch>0 && ch<4){
                        a=accounts[ch-1];
                    }else{
                        System.out.println("Invalid Choice!");
                    }
                    while(a!=null && choice2!=6){
                System.out.println("1. Check Balance\n2. Deposit\n3. Withdraw\n4. Account Details\n5. Transaction History\n6. Back to Main Menu");
                System.out.print("Enter Your Choice:");
                choice2 = sc.nextInt();
                sc.nextLine();
                switch(choice2){
                    case 1:
                        System.out.println("You Remaining Balance:"+a.getBalance());
                        break;
                    case 2:
                        System.out.print("Enter the Amount to Deposit:");
                        int x =sc.nextInt();
                        a.deposit(x);
                        break;
                    case 3:
                        System.out.print("Enter the Amount to Withdraw:");
                        int withdraw =sc.nextInt();
                        a.withdraw(withdraw);
                        break;
                    case 4:
                        a.displayDetails();
                        break;
                    case 5:
                        a.displayHistory();
                        break;
                    case 6:
                        System.out.println("Going to Main Menu");
                        break;
                    default:
                        System.out.println("Enter Valid Choice");
                        break;
                }
            }choice2=0;
                    break;
                case 2:
                    System.out.println("========== ATM SYSTEM ==========");
                    for(BankAccount b:accounts){
                        System.out.println(b.getName()+"-"+b.getBalance());
                    }
                    break;
                case 3:
                    System.out.println("Enter Account Holder's Name:");
                    String s=sc.nextLine();
                    BankAccount c=null;
                    for(BankAccount b:accounts){
                        if(b.getName().equalsIgnoreCase(s)){
                            c=b;
                            break;
                        }
                    }
                    if(c!=null){
                        c.displayDetails();
                    }else{
                        System.out.println("Account Not Found");
                    }
                    break;
                case 4:
                    System.out.println("Thank You for Using ATM");
                    break;
                default:   
                    System.out.println("Enter Valid Choice");
                    break;
            }
            
        }while(choice1!=4);
        sc.close();
    }
}
