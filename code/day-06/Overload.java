class Overload{
    static double area(double side){
        return side*side;
    }
    static double area(double length, double width){
        return length*width;
    }
    public static void main(String[] args){
        System.out.println(area(10));
        System.out.println(area(10,5));
    }
}