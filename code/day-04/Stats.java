class Stats{
    static long sum(int[] a){
        long total=0;
        for(int i=0;i<a.length;i++){
            total+=a[i];
        }return total;
    }
    static double average(int[] a){
        if(a.length==0){
            throw new IllegalArgumentException("Array Must Not Be Empty");
        }
        long total=sum(a);
        return (double)total/a.length;
    }
    public static void main(String args[]){
        int[] arr={3,5,6};
        long total=sum(arr);
        double average=average(arr);
        System.out.println(total);
        System.out.println(average);
        average(new int[0]);
    }
}