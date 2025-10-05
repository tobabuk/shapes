package bukiet.shapes;

public class Rectangle extends Shape{
     double width;
     double length;

    public Rectangle(double width, double length)
    {
        this.width = width;
        this.length = length;
    }

    @Override
    public double area() {
      return width * length;

    }

    @Override
    public double perimeter() {
        return  width + width + length + length;
    }

    @Override
    public String toString() {
        return "The area of a rectangle is: " + area() + "\nThe perimeter of a rectangle is: " + perimeter();
    }
}
