class Report{
    public static void main(String[] args){
        long total=0;
        if(args.length == 0){
            System.out.println("Usage: java Report <numbers>");
            return;
        }else{
            for(int i = 0; i < args.length; i++){
                total += Long.parseLong(args[i]);
            }
        }
        System.out.println(total);
    }
}