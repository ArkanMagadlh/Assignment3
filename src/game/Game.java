import biuoop.GUI;
import biuoop.DrawSurface;
import biuoop.Sleeper;
import geometry.Point;
import geometry.Rectangle;
import geometry.Velocity;
import sprites.*;

import java.awt.Color;

public class Game {
    private SpriteCollection sprites;
    private GameEnvironment environment;
    private GUI gui;
    private Sleeper sleeper;

    public Game() {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
    }

    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }

    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }

    public void initialize() {
        this.gui = new GUI("Arkanoid", 800, 600);
        this.sleeper = new Sleeper();

        // 1. Create the Environment Borders
        // We create blocks at the edges to stop the ball from leaving
        int borderThickness = 25; // Looks like the gray border is about 25px
        int screenWidth = 800;
        int screenHeight = 600;

        // Top Border
        Block topBorder = new Block(new Rectangle(new Point(0, 0), screenWidth, borderThickness), Color.GRAY);
        topBorder.addToGame(this);

        // Left Border
        Block leftBorder = new Block(new Rectangle(new Point(0, borderThickness), borderThickness, screenHeight - borderThickness), Color.GRAY);
        leftBorder.addToGame(this);

        // Right Border
        Block rightBorder = new Block(new Rectangle(new Point(screenWidth - borderThickness, borderThickness), borderThickness, screenHeight - borderThickness), Color.GRAY);
        rightBorder.addToGame(this);

        // Bottom Border (The "Death Region" - optional, but shown in your screenshot as a gray bar)
        Block bottomBorder = new Block(new Rectangle(new Point(0, screenHeight - borderThickness), screenWidth, borderThickness), Color.GRAY);
        bottomBorder.addToGame(this);

        // 2. Create the Colored sprites.Block Pattern (The Staircase)
        Color[] rowColors = {Color.GRAY, Color.RED, Color.YELLOW, Color.BLUE, Color.PINK, Color.GREEN};
        int blockWidth = 50;
        int blockHeight = 25;
        int rows = 6;
        int startY = 100; // Vertical starting position
        int rightEdge = screenWidth - borderThickness; // Start placing from the right wall

        for (int i = 0; i < rows; i++) {
            Color color = rowColors[i];

            // Row 0 has 12 blocks, Row 1 has 11, etc.
            // The logic: 12 blocks minus the row index
            int numBlocks = 12 - i;

            for (int j = 0; j < numBlocks; j++) {
                // Calculate X position:
                // Start at rightEdge, move left by blockWidth for each block (j+1)
                int x = rightEdge - (j + 1) * blockWidth;
                int y = startY + i * blockHeight;

                Rectangle rect = new Rectangle(new Point(x, y), blockWidth, blockHeight);
                Block block = new Block(rect, color);
                block.addToGame(this);
            }
        }

        // 3. Create the sprites.Paddle
        // Centered at bottom
        int paddleWidth = 100; // Standard paddle width
        int paddleHeight = 15;
        int paddleX = (screenWidth / 2) - (paddleWidth / 2);
        int paddleY = screenHeight - borderThickness - paddleHeight - 10; // Slightly above bottom border

        Rectangle paddleRect = new Rectangle(new Point(paddleX, paddleY), paddleWidth, paddleHeight);
        Paddle paddle = new Paddle(gui.getKeyboardSensor(), paddleRect, Color.YELLOW);
        paddle.addToGame(this);

        // 4. Create Two Balls (as typically required, or just one)
        // Let's create one white ball as shown in screenshot
        Ball ball = new Ball(400, 500, 5, Color.WHITE);
        ball.setVelocity(Velocity.fromAngleAndSpeed(0, 5)); // Moving straight up
        ball.setGameEnvironment(this.environment);
        ball.addToGame(this);
    }

    public void run() {
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;

        while (true) {
            long startTime = System.currentTimeMillis(); // timing

            DrawSurface d = gui.getDrawSurface();

            // Draw the blue background
            d.setColor(Color.BLUE.darker());
            d.fillRectangle(0, 0, 800, 600);

            this.sprites.drawAllOn(d);
            gui.show(d);
            this.sprites.notifyAllTimePassed();

            // timing
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
        }
    }
}