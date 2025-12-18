import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import geometry.Point;
import geometry.Rectangle;
import geometry.Velocity;

import java.awt.Color;

public class Paddle implements Sprite, Collidable {
    private biuoop.KeyboardSensor keyboard;
    private Rectangle rect;
    private java.awt.Color color;
    private int speed;

    public Paddle(biuoop.KeyboardSensor keyboard, Rectangle rect, java.awt.Color color) {
        this.keyboard = keyboard;
        this.rect = rect;
        this.color = color;
        this.speed = 5; // Default speed
    }

    public void moveLeft() {

        if (this.rect.getUpperLeft().getX() > 20) {
            Point newUpperLeft = new Point(this.rect.getUpperLeft().getX() - speed, this.rect.getUpperLeft().getY());
            this.rect = new Rectangle(newUpperLeft, this.rect.getWidth(), this.rect.getHeight());
        }
    }

    public void moveRight() {
        if (this.rect.getUpperLeft().getX() + this.rect.getWidth() < 780) {
            Point newUpperLeft = new Point(this.rect.getUpperLeft().getX() + speed, this.rect.getUpperLeft().getY());
            this.rect = new Rectangle(newUpperLeft, this.rect.getWidth(), this.rect.getHeight());
        }
    }

    // === Sprite Interface ===
    public void timePassed() {
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        }
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }
    }

    public void drawOn(DrawSurface d) {
        d.setColor(this.color);
        d.fillRectangle((int) this.rect.getUpperLeft().getX(),
                (int) this.rect.getUpperLeft().getY(),
                (int) this.rect.getWidth(),
                (int) this.rect.getHeight());
        d.setColor(Color.BLACK);
        d.drawRectangle((int) this.rect.getUpperLeft().getX(),
                (int) this.rect.getUpperLeft().getY(),
                (int) this.rect.getWidth(),
                (int) this.rect.getHeight());
    }

    public Rectangle getCollisionRectangle() {
        return this.rect;
    }

    public Velocity hit(Point collisionPoint, Velocity currentVelocity) {
        double width = this.rect.getWidth();
        double x = this.rect.getUpperLeft().getX();
        double hitX = collisionPoint.getX();
        double regionWidth = width / 5;

        double currentSpeed = Math.sqrt(Math.pow(currentVelocity.getDx(), 2) + Math.pow(currentVelocity.getDy(), 2));


        if (hitX < x + regionWidth) {
            // Region 1 (Left-most): Bounce 300 degrees (-60)
            return Velocity.fromAngleAndSpeed(300, currentSpeed);
        } else if (hitX < x + 2 * regionWidth) {
            // Region 2: Bounce 330 degrees
            return Velocity.fromAngleAndSpeed(330, currentSpeed);
        } else if (hitX < x + 3 * regionWidth) {

            return new Velocity(currentVelocity.getDx(), -currentVelocity.getDy());
        } else if (hitX < x + 4 * regionWidth) {
            return Velocity.fromAngleAndSpeed(30, currentSpeed);
        } else {
            return Velocity.fromAngleAndSpeed(60, currentSpeed);
        }
    }

    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}