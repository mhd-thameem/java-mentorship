abstract class Shape {
    abstract double area();
    String name() {
        return "Shape";
    }
}

class Circle extends Shape {
    private final double r;
    Circle(double r) {
        this.r = r;
    }
    @Override
    double area() {
        return Math.PI * r * r;
    }
    @Override
    String name(){
        return "circle";
    }
}
class Rectangle extends Shape {
    private final double h;
    private final double w;
    Rectangle(double h, double w) {
        this.h = h;
        this.w = w;
    }
    double area() {
        return h * w;
    }
    @Override
    String name(){
        return "rectangle";
    }
}

class Shapes {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(1.5), new Rectangle(2, 3) };
        for (Shape s : shapes) {
            System.out.println(s.name() + " " + s.area());
        }
    }
}