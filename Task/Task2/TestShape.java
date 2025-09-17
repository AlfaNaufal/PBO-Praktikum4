public class TestShape {
    public static void main(String[] args) {
        // Test Shape
        Shape s1 = new Shape();
        System.out.println(s1); // default constructor
        Shape s2 = new Shape("blue", false);
        System.out.println(s2);

        // Test Circle
        Circle c1 = new Circle();
        System.out.println(c1);
        Circle c2 = new Circle(2.5, "red", true);
        System.out.println(c2);
        System.out.println("Area = " + c2.getArea());
        System.out.println("Perimeter = " + c2.getPerimeter());

        // Test Rectangle
        Rectangle r1 = new Rectangle();
        System.out.println(r1);
        Rectangle r2 = new Rectangle(2.0, 4.0, "yellow", false);
        System.out.println(r2);
        System.out.println("Area = " + r2.getArea());
        System.out.println("Perimeter = " + r2.getPerimeter());

        // Test Square
        Square sq1 = new Square();
        System.out.println(sq1);
        Square sq2 = new Square(5.0, "black", true);
        System.out.println(sq2);
        sq2.setSide(10.0);
        System.out.println("After setSide: " + sq2);
    }
}