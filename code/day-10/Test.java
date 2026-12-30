import java.util.*;
record Money(long amount) { }

class Test {
    public static void main(String[] args) {
        System.out.println(new Money(100));
        System.out.println(new Money(100).equals(new Money(100)));
        Set<Money> set = new HashSet<>();
        set.add(new Money(100));
        System.out.println(set.contains(new Money(100)));
    }
}