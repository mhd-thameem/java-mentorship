class Reverse {
    static String reverse(String s){
        if(s==null){
            throw new NullPointerException("String is null");
        }
        return new StringBuilder(s).reverse().toString();
    }
    public static void main(String[] args) {
        System.out.println(reverse("abc"));
        System.out.println(reverse(""));
        System.out.println(reverse(null));
    }
}