import biuoop.GUI;
import biuoop.DrawSurface;
import biuoop.Sleeper;
import game.GameEnvironment;
import geometry.Point;
import geometry.Rectangle;
import sprites.Ball;
import sprites.Block;

import java.awt.Color;
public class Main {
    public static void main(String[] args) {
        GUI gui = new GUI("Collision Test", 800, 600);
        Sleeper sleeper = new Sleeper();
        GameEnvironment environment = new GameEnvironment();
        Block topBlock = new Block(new Rectangle(new Point(0, 0), 800, 20), Color.GRAY);
        environment.addCollidable(topBlock);
        Block bottomBlock = new Block(new Rectangle(new Point(0, 580), 800, 20), Color.GRAY);
        environment.addCollidable(bottomBlock);
        Block leftBlock = new Block(new Rectangle(new Point(0, 20), 20, 560), Color.GRAY);
        environment.addCollidable(leftBlock);
        Block rightBlock = new Block(new Rectangle(new Point(780, 20), 20, 560), Color.GRAY);
        environment.addCollidable(rightBlock);
        Block b1 = new Block(new Rectangle(new Point(400, 300), 100, 30), Color.BLUE);
        environment.addCollidable(b1);
        Block b2 = new Block(new Rectangle(new Point(200, 400), 30, 100), Color.RED);
        environment.addCollidable(b2);
        Ball ball = new Ball(100, 100, 10, Color.BLACK);
        ball.setVelocity(5, 5);
        ball.setGameEnvironment(environment);

        while (true) {
            DrawSurface d = gui.getDrawSurface();
            d.setColor(Color.WHITE);
            d.fillRectangle(0, 0, 800, 600); // Clear screen
            topBlock.drawOn(d);
            bottomBlock.drawOn(d);
            leftBlock.drawOn(d);
            rightBlock.drawOn(d);
            b1.drawOn(d);
            b2.drawOn(d);
            ball.moveOneStep();
            ball.drawOn(d);
            gui.show(d);
            sleeper.sleepFor(50);
        }

    }
}