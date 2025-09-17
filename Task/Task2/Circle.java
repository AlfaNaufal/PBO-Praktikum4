public class Circle extends Shape {
    private double radius;

    // Constructors
    public Circle() {
        super();       // call Shape()
        this.radius = 1.0;
    }

    public Circle(double radius) {
        super();       // default color and filled
        this.radius = radius;
    }

    public Circle(double radius, String color, boolean filled) {
        super(color, filled); // call Shape(color, filled)
        this.radius = radius;
    }

    // Getter & setter
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Methods
    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "A Circle with radius=" + radius + ", which is a subclass of " + super.toString();
    }
}