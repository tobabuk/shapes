package bukiet.shapes;

public class Circle extends Shape  {
    double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.pow(Math.PI*radius, 2);
    }

    @Override
    public double perimeter() {
        return (Math.pow(Math.PI*radius, 2) * 2);

    }

    @Override
    public String toString() {
        return "The area of the circle is: " + area() + "\nThe perimeter of the circle is: " + perimeter();
    }
}
