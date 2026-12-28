class Search{
    static int indexOf(int[] a, int target){
        for(int i=0;i<a.length;i++){
            if(a[i]==target){
                return i;
            }
        }return -1;
    }
    public static void main(String args[]){
        int[] arr={4, 8, 15, 16};
        System.out.println(indexOf(arr,15));
        System.out.println(indexOf(arr,99));
    }
}