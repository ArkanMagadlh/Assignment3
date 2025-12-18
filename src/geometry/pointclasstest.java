import geometry.Point;

public class pointclasstest {
    public static void main(String[] args) {
        // Create some points
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 4);

        // Test distance
        System.out.println("Distance: " + p1.distance(p2)); // should print 5.0

        // Test equals
        System.out.println("Are they equal? " + p1.equals(p2)); // should print false

        // Test getters
        System.out.println("p1 x: " + p1.getX()); // should print 0
        System.out.println("p1 y: " + p1.getY()); // should print 0
    }
}
