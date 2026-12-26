class BankAccount{
    private double balance;
    private String owner;
    BankAccount(String owner){
        if(owner==null){
            throw new NullPointerException("owner is null");
        }else if(owner.isBlank()){
            throw new IllegalArgumentException("owner is blank");
        }
        this.owner = owner;
    }
    public String getOwner(){
        return this.owner;
    }
    public void deposit(double amount){
        if(amount<=0){
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance+=amount;
    }
    public double getBalance(){
        return balance;
    }
}
class Account{
    public static void main(String[] args){
        BankAccount a = new BankAccount("Thameem");
        System.out.println(a.getOwner());
        System.out.println(a.getBalance());
    }
}