import biuoop.DrawSurface;
import geometry.Line;
import geometry.Point;
import geometry.Velocity;

import java.awt.Color;

public class Ball implements Sprite {
    private Point center;
    private int r;
    private Color color;
    private Velocity velocity;
    private GameEnvironment gameEnvironment; // 1. New Field

    // Constructors
    public Ball(Point center, int r, Color color) {
        this.center = center;
        this.r = r;
        this.color = color;
    }

    public Ball(int x, int y, int r, Color color) {
        this(new Point(x, y), r, color);
    }


    public void setGameEnvironment(GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;
    }


    public int getX() { return (int) this.center.getX(); }
    public int getY() { return (int) this.center.getY(); }
    public int getSize() { return this.r; }
    public Color getColor() { return this.color; }
    public Velocity getVelocity() { return this.velocity; }

    public void setVelocity(Velocity v) { this.velocity = v; }
    public void setVelocity(double dx, double dy) { this.velocity = new Velocity(dx, dy); }

    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle(this.getX(), this.getY(), this.r);
    }


    public void moveOneStep() {
        // 1. Calculate trajectory
        Point start = this.center;
        Point end = this.velocity.applyToPoint(this.center);
        Line trajectory = new Line(start, end);

        // 2. Check for collisions
        CollisionInfo info = this.gameEnvironment.getClosestCollision(trajectory);

        if (info == null) {
            // No hit: move normally
            this.center = end;
        } else {

            Point p = info.collisionPoint();

            double newX = p.getX() - this.velocity.getDx() / 1000.0;
            double newY = p.getY() - this.velocity.getDy() / 1000.0;

            this.center = new Point(newX, newY);


            Collidable objectHit = info.collisionObject();
            Velocity newV = objectHit.hit(p, this.velocity);
            this.velocity = newV;
        }
    }

    public void moveOneStepInBounds(int left, int top, int right, int bottom) {
        double x = this.center.getX();
        double y = this.center.getY();
        double dx = this.velocity.getDx();
        double dy = this.velocity.getDy();

        // Bounce horizontally
        if (x + r + dx > right) {
            dx = -dx;
            x = right - r;
        } else if (x - r + dx < left) {
            dx = -dx;
            x = left + r;
        }

        // Bounce vertically
        if (y + r + dy > bottom) {
            dy = -dy;
            y = bottom - r;
        } else if (y - r + dy < top) {
            dy = -dy;
            y = top + r;
        }

        // Update velocity and position
        this.velocity = new Velocity(dx, dy);
        this.center = this.velocity.applyToPoint(new Point(x, y));
    }
    @Override
    public void timePassed() {
        moveOneStep();
    }

    // 3. Add addToGame
    public void addToGame(Game g) {
        g.addSprite(this);
    }
}