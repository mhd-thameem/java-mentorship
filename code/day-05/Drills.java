class Drills{
    static int max(int[] a){
        if(a.length==0){
            throw new IllegalArgumentException("Array is empty");
        }
        int best=a[0];
        for(int i=1;i<a.length;i++){
            if(a[i]>best){
                best=a[i];
            }
        }return best;
    }
    public static void main(String[] args){
        int[] arr={3, 9, 2};
        System.out.println(max(arr));
        System.out.println(max(new int[0]));
    }
}