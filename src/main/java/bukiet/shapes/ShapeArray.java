package bukiet.shapes;

import java.sql.Array;
import java.util.Arrays;

public class ShapeArray {

    public static void main(String[] args) {
        Circle c = new Circle(9);
        Rectangle r = new Rectangle(3, 4);
        Triangle t = new Triangle(3, 4, 3);

        Shape[] shapeArray = {c,r,t};


         for( int i = 0; i < shapeArray.length; i++){
            System.out.println(shapeArray[i].toString());
        }
    }

}
