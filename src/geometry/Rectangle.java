import geometry.Line;
import geometry.Point;

import java.util.ArrayList;

public class Rectangle {
    private Point upperLeft;
    private double width;
    private double height;
    // Create a new rectangle with location and width/height.
    public Rectangle(Point upperLeft, double width, double height){
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
    }

    // Return a (possibly empty) List of intersection points
    // with the specified line.
    public java.util.List<Point> intersectionPoints(Line line) {
        Point upperRight = new Point(upperLeft.x + width, upperLeft.y);
        Point lowerLeft = new Point(upperLeft.x, upperLeft.y + height);
        Point lowerRight = new Point(upperLeft.x + width, upperLeft.y + height);

        Line l1 = new Line(upperLeft, upperRight);   // top
        Line l2 = new Line(upperLeft, lowerLeft);    // left
        Line l3 = new Line(lowerLeft, lowerRight);   // bottom
        Line l4 = new Line(upperRight, lowerRight);  // right

        java.util.List<Point> list = new ArrayList<Point>();

        if (line.isIntersecting(l1)) list.add(line.intersectionWith(l1));
        if (line.isIntersecting(l2)) list.add(line.intersectionWith(l2));
        if (line.isIntersecting(l3)) list.add(line.intersectionWith(l3));
        if (line.isIntersecting(l4)) list.add(line.intersectionWith(l4));

        return list;
    }

    // Return the width and height of the rectangle
    public double getWidth(){
        return width;
    }
    public double getHeight(){
        return height;
    }

    // Returns the upper-left point of the rectangle.
    public Point getUpperLeft(){
        return upperLeft;
    }


}