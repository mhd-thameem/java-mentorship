class Account{
    private int balance;
    private String owner;
    public Account( String owner,int balance){
        if(owner == null){
            throw new NullPointerException("owner is null");
        }
        if(owner.isBlank()){
            throw new IllegalArgumentException("owner is blank");
        }
        if(balance < 0){
            throw new IllegalArgumentException("balance is negative");
        }
        this.owner = owner;
        this.balance = balance;
    }
    void deposit(int amount){
        if(amount <= 0){
            throw new IllegalArgumentException("amount is non positive");
        }else{
            balance += amount;
        }
    }
    String getOwner(){
        return owner;
    }
    int getBalance(){
        return balance;
    }
}
class BankAccount{
    public static void main(String[] args){
        Account account1 = new Account("John",3000);
    }
}