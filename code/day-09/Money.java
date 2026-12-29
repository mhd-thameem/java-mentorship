import java.util.*;
class Money {
    private final long amount;
    Money(long amount) { this.amount = amount; }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Money)) {
            return false;
        }
        Money other = (Money) o;
        return amount == other.amount;
    }
    @Override
    public int hashCode() {
        return (int) amount;
    }
    @Override
    public String toString() {
        return "Money{amount=" + this.amount+ "}";
    }
    public static void main(String[] args) {
        Money m1 = new Money(100);
        Money m2 = new Money(100);
        System.out.println(m1 == m2);
        System.out.println(m1.equals(m2));
        Set<Money> set = new HashSet<>();
        set.add(new Money(100));
        System.out.println(set.contains(new Money(100)));
        System.out.println(new Money(100));
    }
}