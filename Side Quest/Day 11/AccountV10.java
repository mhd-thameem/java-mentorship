import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
class BankAccount {
    private String accountHolder;
    private int balance;
    private final ArrayList<String>transactions=new ArrayList<>();
    static int totalAccounts;
    BankAccount(String accountHolder,int balance){
        this.accountHolder=accountHolder;
        this.balance=balance;
        totalAccounts++;
    }
    void displayDetails(){
        System.out.println("Account Holder Name:"+this.getName()+" Balance:"+this.getBalance());
    }
    boolean deposit(int amount){
        if(amount>0){
            this.balance+=amount;
            System.out.println("Deposit Successful");
            this.transactions.add("Deposited:"+amount);
            System.out.println("Updated Balance:"+getBalance());
            return true;
        }else{
            System.out.println("Deposit Amount must be greater Than Zero!");
            return false;
        }
    }
    boolean withdraw(int amount){
        if(amount>0 && amount%100==0 && amount<=this.balance){
            this.balance-=amount;
            System.out.println("Withdrawal Successful");
            this.transactions.add("Withdrawn:"+amount);
            System.out.println("Updated Balance:"+getBalance());
            return true;
        }else if(amount<=0){
            System.out.println("Amount Should be Positive");
            return false;
        }else if(amount%100!=0 ){
            System.out.println("Amount Should be Multiple of 100");
            return false;
        }else{
            System.out.println("Amount Should Not Exceed Balance");
            return false;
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
    static void displayTotalAccounts() {
        System.out.println("Total Accounts Created: " + totalAccounts);
    }
}
class AccountV10{
    static void saveAccounts(ArrayList<BankAccount> accounts) throws IOException {
        try(FileWriter writer =new FileWriter("accounts.txt")){
            for(BankAccount a:accounts){
                writer.write(a.getName()+","+a.getBalance());
                writer.write(System.lineSeparator());
            }
        }
    }
    static void displayAllAccounts(ArrayList<BankAccount>accounts){
        System.out.println("========== ATM SYSTEM ==========");
        for(BankAccount b:accounts){
            System.out.println(b.getName()+"-"+b.getBalance());
        }
    }
    static void searchAccount(ArrayList<BankAccount>accounts,String s){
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
    }
    static boolean createAccount(ArrayList<BankAccount>accounts,String n,int d){
        if(d<=0){
            System.out.println("Deposit Should be Positive");
            return false;
        }else{
            accounts.add(new BankAccount(n,d));
            return true;
        }
    }
    static BankAccount selectAccount(ArrayList<BankAccount>accounts,Scanner sc){
        System.out.println("Select Account:");
        int count=1;
        for(BankAccount l:accounts){
            System.out.println(count+"."+l.getName());
            count++;
        }
        int ch;
        try{
            ch=sc.nextInt();
            sc.nextLine();
        }catch(InputMismatchException e){
            System.out.println("Please enter a valid integer!");
            sc.nextLine();
            return null;
        }
        if(ch>0 && ch<=accounts.size()){
            return accounts.get(ch-1);
        }else{
            System.out.println("Invalid Choice!");
        }
        return null;    
    }
    static boolean removeAccount(ArrayList<BankAccount>accounts,String m){
        for(int i=0;i<accounts.size();i++){
            if(accounts.get(i).getName().equalsIgnoreCase(m)){
                accounts.remove(i);
                return true;
            }
            
        }
        System.out.println("Account Doesn't Exist!");
        return false;
    }
    public static void main(String[] args) throws IOException{
        Scanner sc=new Scanner(System.in);
        ArrayList<BankAccount>accounts=new ArrayList<>();
        try(BufferedReader read=new BufferedReader(new FileReader("accounts.txt"))){
            String k=read.readLine();
            while(k!=null){
                String[] st=k.split(",");
                String name=st[0];
                int balance=Integer.parseInt(st[1]);
                accounts.add(new BankAccount(name,balance));
                k=read.readLine();
            }
        }
        int choice1=0,choice2 = 0;
        do{
            System.out.println("========== ATM SYSTEM ==========");
            System.out.println("1. Select Account\n2. Display All Accounts\n3.Search Account\n4.Create New Account\n5.Remove Account\n6. Exit");
            System.out.print("Enter Your Choice:");
            try{
                choice1=sc.nextInt();
                sc.nextLine();
            }catch(InputMismatchException e){
                System.out.println("Please enter a valid integer!");
                sc.nextLine();
                continue;
            }
            if(choice1<=0 || choice1>6){
                System.out.println("Enter Valid Input!");
                continue;
            }
            BankAccount a = null;
            switch(choice1){
                case 1:
                    if(accounts.size()==0){
                        System.out.println("Account Count is Zero");
                        break;
                    }
                    a=selectAccount(accounts,sc);
                    while(a!=null && choice2!=6){
                        System.out.println("1. Check Balance\n2. Deposit\n3. Withdraw\n4. Account Details\n5. Transaction History\n6. Back to Main Menu");
                        System.out.print("Enter Your Choice:");
                        try{
                            choice2=sc.nextInt();
                            sc.nextLine();
                        }catch(InputMismatchException e){
                            System.out.println("Please enter a valid integer!");
                            sc.nextLine();
                            continue;
                        }
                        if(choice2<=0||choice2>6){
                            System.out.println("Enter Valid Input!");
                            continue;
                        }
                        switch(choice2){
                            case 1:
                                System.out.println("You Remaining Balance:"+a.getBalance());
                                break;
                            case 2:
                                System.out.print("Enter the Amount to Deposit:");
                                int x;
                                try{
                                    x=sc.nextInt();
                                    sc.nextLine();
                                }catch(InputMismatchException e){
                                    System.out.println("Please enter a valid integer!");
                                    sc.nextLine();
                                    continue;
                                }
                                if(a.deposit(x)){
                                    saveAccounts(accounts);
                                }
                                break;
                            case 3:
                                System.out.print("Enter the Amount to Withdraw:");
                                int withdraw;
                                try{
                                    withdraw=sc.nextInt();
                                    sc.nextLine();
                                }catch(InputMismatchException e){
                                    System.out.println("Please enter a valid integer!");
                                    sc.nextLine();
                                    continue;
                                }
                                if(a.withdraw(withdraw)){
                                    saveAccounts(accounts);
                                }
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
                    displayAllAccounts(accounts);
                    BankAccount.displayTotalAccounts();
                    break;
                case 3:
                    System.out.println("Enter Account Holder's Name:");
                    String s=sc.nextLine();
                    searchAccount(accounts,s);
                    break;
                case 4:
                    System.out.println("Enter Account Holder's Name:");
                    String n=sc.nextLine();
                    System.out.println("Enter Deposit Amount:");
                    int d;
                    try{
                        d=sc.nextInt();
                        sc.nextLine();
                    }catch(InputMismatchException e){
                        System.out.println("Please enter a valid integer!");
                        sc.nextLine();
                        continue;
                    }
                    if(createAccount(accounts,n,d)){
                        saveAccounts(accounts);
                    }
                    BankAccount.displayTotalAccounts();
                    break;
                case 5:
                    System.out.println("Enter Account Holder's Name:");
                    String m=sc.nextLine();
                    if(removeAccount(accounts,m)){
                        saveAccounts(accounts);
                    }
                    break;
                case 6:
                    System.out.println("Thank You for Using ATM");
                    break;
                default:   
                    System.out.println("Enter Valid Choice");
                    break;
            }
            
        }while(choice1!=6);
        sc.close();
    }
}
