class Halve{
    public static void main(String args[]){
        double x=100;
        int cnt=0;
        while(x>1){
            System.out.println(x);
            x/=2;
            cnt++;
        }
        System.out.println(cnt);
    }
}