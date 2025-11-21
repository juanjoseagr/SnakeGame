/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamesnake;

import java.awt.Point;
import java.util.LinkedList;
import java.util.Random;

public class GameModel {
    private final int width;
    private final int height;
    private LinkedList<Point> snake;
    private Point apple;
    private Direction dir;
    private boolean running;
    private int score;
    private Random rand;

    public GameModel(int width, int height) {
        this.width = width;
        this.height = height;
        rand = new Random();
        initGame();
    }

    public void initGame() {
        snake = new LinkedList<>();
        int startX = width / 2;
        int startY = height / 2;

        snake.add(new Point(startX, startY));
        snake.add(new Point(startX - 1, startY));
        snake.add(new Point(startX - 2, startY));

        dir = Direction.RIGHT;
        score = 0;
        running = true;
        placeApple();
    }

    private void placeApple() {
        while (true) {
            int x = rand.nextInt(width);
            int y = rand.nextInt(height);
            Point p = new Point(x, y);
            if (!snake.contains(p)) {
                apple = p;
                break;
            }
        }
    }

    public void update() {
        if (!running) return;

        Point head = snake.getFirst();
        Point newHead = new Point(head.x, head.y);

        switch (dir) {
            case UP:    newHead.y--; break;
            case DOWN:  newHead.y++; break;
            case LEFT:  newHead.x--; break;
            case RIGHT: newHead.x++; break;
        }

        if (newHead.x < 0 || newHead.x >= width || newHead.y < 0 || newHead.y >= height) {
            running = false;
            return;
        }

        if (snake.contains(newHead)) {
            running = false;
            return;
        }

        snake.addFirst(newHead);

        if (newHead.equals(apple)) {
            score += 1;
            placeApple();
        } else {
            snake.removeLast();
        }
    }

    public void setDirection(Direction d) {
        if (d == Direction.LEFT && dir == Direction.RIGHT) return;
        if (d == Direction.RIGHT && dir == Direction.LEFT) return;
        if (d == Direction.UP && dir == Direction.DOWN) return;
        if (d == Direction.DOWN && dir == Direction.UP) return;
        dir = d;
    }

    public LinkedList<Point> getSnake() { return snake; }
    public Point getApple() { return apple; }
    public boolean isRunning() { return running; }
    public int getScore() { return score; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public void restart() {
        initGame();
    }
}

