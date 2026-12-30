import java.util.*;
class Money {
    private final long amount;
    Money(long amount) { this.amount = amount; }
    Money plus(Money other) {
        long sum = this.amount + other.amount;
        return new Money(sum);
    }
    @Override
    public String toString() {
        return "Money{amount=" + this.amount+ "}";
    }
    public static void main(String[] args) {
        Money m1 = new Money(100);
        Money m2 = new Money(50);
        Money m3 = m1.plus(m2);
        System.out.println(m3);
        System.out.println(m1);
        System.out.println(m2);
    }
}