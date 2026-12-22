import java.util.Scanner;
public class ShoppingBillCalculator {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("========== SUPERMARKET BILL ==========");
        System.out.println();
        System.out.print("Product 1:");
        String Productname=sc.nextLine();
        System.out.print("Price:");
        double price=sc.nextDouble();
        System.out.print("Quantity:");
        int quantity=sc.nextInt();sc.nextLine();
        System.out.println();
        System.out.print("Product 2:");
        String Productname2=sc.nextLine();
        System.out.print("Price:");
        double price2=sc.nextDouble();
        System.out.print("Quantity:");
        int quantity2=sc.nextInt();sc.nextLine();
        System.out.println();
        System.out.print("Product 3:");
        String Productname3=sc.nextLine();
        System.out.print("Price:");
        double price3=sc.nextDouble();
        System.out.print("Quantity:");
        int quantity3=sc.nextInt();sc.nextLine();
        System.out.println();
        System.out.println("========== BILL SUMMARY ==========");
        System.out.println();
        System.out.println(Productname+":"+price*quantity);
        System.out.println(Productname2+":"+price2*quantity2);
        System.out.println(Productname3+":"+price3*quantity3);
        System.out.println();
        double total=(price*quantity)+(price2*quantity2)+(price3*quantity3);
        System.out.println("Sub Total:"+total);
        double discount=total/10;
        System.out.println("Discount (10%):"+discount);
        System.out.println();
        double finalAmount=total-discount;
        System.out.println("Final Amount:"+finalAmount);
        System.out.println();
        System.out.println("=====================================");
        sc.close();
    }
}
