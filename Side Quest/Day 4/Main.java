class BankAccount {
    String accountHolder;
    int balance;
    BankAccount(String accountHolder,int balance){
        this.accountHolder=accountHolder;
        this.balance=balance;
    }
    void displayDetails(){
        System.out.println("Account Holder Name:"+this.accountHolder+" Balance:"+this.balance);
    }
    void deposit(int amount){
        if(amount>0){
            this.balance+=amount;
        }else{
            System.out.println("Deposit Amount must be greater Than Zero!");
        }
    }
    void withdraw(int amount){
        if(amount>0 && amount%100==0 && amount<=this.balance){
            this.balance-=amount;
        }else if(amount<0){
            System.out.println("Amount Should be Positive");
        }else if(amount>this.balance){
            System.out.println("Amount Should Not Exceed Balance");
        }else{
            System.out.println("Amount Should be Multiple of 100");
        }
    }
}
class Main{
    public static void main(String[] args){
        BankAccount acc1=new BankAccount("Azeem",30000);
        BankAccount acc2=new BankAccount("Kareem",8900);
        acc1.deposit(5000);
        acc2.withdraw(1000);
        acc1.displayDetails();
        acc2.displayDetails();
    }
}
