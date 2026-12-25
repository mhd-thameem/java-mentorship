class Prime{
    static boolean isPrime(int n){
        if(n<=1)return false;
        double m=Math.sqrt(n);
        for (int i=2;i<=m;i++){
            if(n%i==0)return false;
        }return true;
    }
    public static void main(String[] args){
        System.out.println(isPrime(10));
        System.out.println(isPrime(13));
    }
}