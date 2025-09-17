public class Square extends Rectangle {

    // Constructors
    public Square() {
        super(1.0, 1.0);   // default side = 1.0
    }

    public Square(double side) {
        super(side, side); // ensure width = length
    }

    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    // Getter & setter for side
    public double getSide() {
        return getLength(); // or getWidth(), both same
    }

    public void setSide(double side) {
        super.setLength(side);
        super.setWidth(side);
    }

    // Override setWidth & setLength to maintain square shape
    @Override
    public void setWidth(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    @Override
    public void setLength(double side) {
        super.setLength(side);
        super.setWidth(side);
    }

    @Override
    public String toString() {
        return "A Square with side=" + getSide()
                + ", which is a subclass of " + super.toString();
    }
}