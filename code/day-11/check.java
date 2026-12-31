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
}
class check{
    public static void main(String[] args){
        System.out.println(new BankAccount("Thameem"));
    }
}