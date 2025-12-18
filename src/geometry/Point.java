public class Point {
    double x;
    double y;
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // distance -- return the distance of this point to the other point
    public double distance(Point other) {
        return Math.sqrt((other.x-x)*(other.x-x) + (other.y-y)*(other.y-y));
    }

    // equals -- return true is the points are equal, false otherwise
    public boolean equals(Point other) {
        if (x == other.x && y == other.y) {
            return true;
        }
        return false;
    }

    // Return the x and y values of this point
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
}