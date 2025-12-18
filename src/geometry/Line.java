public class Line {
    Point start;
    Point end;
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    // Return the length of the line
    public double length() {
        return start.distance(end);
    }

    // Returns the middle point of the line
    public Point middle() {
        Point middle = new Point((start.x + end.x)/2, (start.y + end.y)/2);
        return middle;
    }

    // Returns the start point of the line
    public Point start() {
        return start;
    }

    // Returns the end point of the line
    public Point end() {
        return end;
    }

    // Returns true if the lines intersect, false otherwise
    public boolean isIntersecting(Line other) {
        double m1, m2, b1, b2;
        double x = 0, y = 0;

        // Handle vertical lines first
        if (this.start.x == this.end.x) { // this line vertical
            x = this.start.x;
            if (other.start.x == other.end.x) return false; // both vertical -> parallel, no intersection
            m1 = (other.end.y - other.start.y) / (other.end.x - other.start.x);
            b1 = other.start.y - m1 * other.start.x;
            y = m1 * x + b1;

        } else if (other.start.x == other.end.x) { // other line vertical
            x = other.start.x;
            m2 = (this.end.y - this.start.y) / (this.end.x - this.start.x);
            b2 = this.start.y - m2 * this.start.x;
            y = m2 * x + b2;

        } else { // both lines non-vertical
            m1 = (other.end.y - other.start.y) / (other.end.x - other.start.x);
            b1 = other.start.y - m1 * other.start.x;
            m2 = (this.end.y - this.start.y) / (this.end.x - this.start.x);
            b2 = this.start.y - m2 * this.start.x;

            if (m1 == m2) return false; // parallel lines, no intersection

            x = (b2 - b1) / (m1 - m2);
            y = m1 * x + b1;
        }

        // Check if intersection is on both line segments
        if (x < Math.min(this.start.x, this.end.x) - 1e-10 || x > Math.max(this.start.x, this.end.x) + 1e-10) return false;
        if (x < Math.min(other.start.x, other.end.x) - 1e-10 || x > Math.max(other.start.x, other.end.x) + 1e-10) return false;
        if (y < Math.min(this.start.y, this.end.y) - 1e-10 || y > Math.max(this.start.y, this.end.y) + 1e-10) return false;
        if (y < Math.min(other.start.y, other.end.y) - 1e-10 || y > Math.max(other.start.y, other.end.y) + 1e-10) return false;

        return true;
    }


    // Returns the intersection point if the lines intersect,
    // and null otherwise.
    public Point intersectionWith(Line other) {
        if (!isIntersecting(other)) {
            return null;
        }
        double m1, m2, b1, b2;
        double x = 0, y = 0;

        if (this.start.x == this.end.x) {
            x = this.start.x;
            if (other.start.x == other.end.x) return null;
            m1 = (other.end.y - other.start.y) / (other.end.x - other.start.x);
            b1 = other.start.y - m1 * other.start.x;
            y = m1 * x + b1;

        } else if (other.start.x == other.end.x) {
            x = other.start.x;
            m2 = (this.end.y - this.start.y) / (this.end.x - this.start.x);
            b2 = this.start.y - m2 * this.start.x;
            y = m2 * x + b2;

        } else { // both lines non-vertical
            m1 = (other.end.y - other.start.y) / (other.end.x - other.start.x);
            b1 = other.start.y - m1 * other.start.x;
            m2 = (this.end.y - this.start.y) / (this.end.x - this.start.x);
            b2 = this.start.y - m2 * this.start.x;

            if (m1 == m2) return null;

            x = (b2 - b1) / (m1 - m2);
            y = m1 * x + b1;
        }

        return new Point(x, y);
    }
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        java.util.List<Point> intersections = rect.intersectionPoints(this);

        if (intersections.isEmpty()) {
            return null; // no intersection
        }

        Point closest = intersections.get(0);
        double minDistance = closest.distance(start);

        for (int i = 1; i < intersections.size(); i++) {
            Point p = intersections.get(i);
            double distance = p.distance(start);
            if (distance < minDistance) {
                closest = p;
                minDistance = distance;
            }
        }

        return closest;
    }


    // equals -- return true is the lines are equal, false otherwise
    public boolean equals(Line other) {
        if(!isIntersecting(other)){
            return true;
        }
        return false;
    }

}
