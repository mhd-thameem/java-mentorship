class Wrap{
    public static void main(String[] args){
        int a = Integer.MAX_VALUE;
        a = Math.addExact(a, 10);
        System.out.println(a);
    }
}