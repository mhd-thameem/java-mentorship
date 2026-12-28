import java.util.ArrayList;
class transactionPractice{
    public static void main(String[] args){
        ArrayList<String> transactions=new ArrayList<>();
        transactions.add("Deposited ₹5000");
        transactions.add("Withdrawn ₹2000");
        transactions.add("Deposited ₹3000");
        System.out.println(transactions.size());
        for(String s:transactions){
            System.out.println(s);
        }
        System.out.println(transactions.get(1));
        transactions.remove(0);
        for(String s:transactions){
            System.out.println(s);
        }
    }
}
