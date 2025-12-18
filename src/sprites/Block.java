import biuoop.DrawSurface;
import geometry.Point;
import geometry.Rectangle;
import geometry.Velocity;

import java.awt.Color;

public class Block implements Collidable , Sprite {
    private Rectangle collisionRectangle;
    private Color color;

    public Block(Rectangle collisionRectangle, Color color) {
        this.collisionRectangle = collisionRectangle;
        this.color = color;
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return this.collisionRectangle;
    }

    // === FIX IS HERE ===
    @Override
    public Velocity hit(Point collisionPoint, Velocity currentVelocity) {
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();

        // This "epsilon" is our margin of error for comparing doubles
        double epsilon = 0.00001;

        double x = collisionPoint.getX();
        double y = collisionPoint.getY();

        double leftX = collisionRectangle.getUpperLeft().getX();
        double rightX = collisionRectangle.getUpperLeft().getX() + collisionRectangle.getWidth();
        double topY = collisionRectangle.getUpperLeft().getY();
        double bottomY = collisionRectangle.getUpperLeft().getY() + collisionRectangle.getHeight();

        // Check horizontal sides (Left or Right)
        // If x is very close to left OR very close to right
        if (Math.abs(x - leftX) < epsilon || Math.abs(x - rightX) < epsilon) {
            dx = -dx; // Reverse horizontal motion
        }

        // Check vertical sides (Top or Bottom)
        // If y is very close to top OR very close to bottom
        if (Math.abs(y - topY) < epsilon || Math.abs(y - bottomY) < epsilon) {
            dy = -dy; // Reverse vertical motion
        }

        return new Velocity(dx, dy);
    }

    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillRectangle((int) collisionRectangle.getUpperLeft().getX(),
                (int) collisionRectangle.getUpperLeft().getY(),
                (int) collisionRectangle.getWidth(),
                (int) collisionRectangle.getHeight());
        surface.setColor(Color.BLACK);
        surface.drawRectangle((int) collisionRectangle.getUpperLeft().getX(),
                (int) collisionRectangle.getUpperLeft().getY(),
                (int) collisionRectangle.getWidth(),
                (int) collisionRectangle.getHeight());
    }
    @Override
    public void timePassed() {
        // For now, blocks are static
    }

    // 3. Add addToGame - adds to BOTH lists
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}