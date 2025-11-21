/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamesnake;

import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import java.util.LinkedList;

public class GamePanel extends JPanel {
    private GameModel model;
    private int cellSize = 20;

    public GamePanel(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(model.getWidth() * cellSize, model.getHeight() * cellSize));
        setBackground(Color.BLACK);
        setFocusable(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        LinkedList<Point> snake = model.getSnake();
        for (int i = 0; i < snake.size(); i++) {
            Point p = snake.get(i);
            g2.setColor(i == 0 ? Color.GREEN.darker() : Color.GREEN);
            g2.fillRect(p.x * cellSize, p.y * cellSize, cellSize, cellSize);
        }

        if (!snake.isEmpty()) {
            Point head = snake.getFirst();
            int eyeSize = 4;
            int offset = 3;
            int eyeX1 = head.x * cellSize + offset;
            int eyeY1 = head.y * cellSize + offset;
            int eyeX2 = head.x * cellSize + cellSize - eyeSize - offset;
            int eyeY2 = head.y * cellSize + offset;

            g2.setColor(Color.WHITE);
            g2.fillOval(eyeX1, eyeY1, eyeSize, eyeSize);
            g2.fillOval(eyeX2, eyeY2, eyeSize, eyeSize);
        }

        Point apple = model.getApple();
        g2.setColor(Color.RED);
        g2.fillOval(apple.x * cellSize, apple.y * cellSize, cellSize, cellSize);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.PLAIN, 16));
        g2.drawString("Puntaje: " + model.getScore(), 5, 15);

        if (!model.isRunning()) {
            String msg = "GAME OVER";
            g2.setFont(new Font("Arial", Font.BOLD, 36));
            g2.setColor(Color.RED);
            int msgWidth = g2.getFontMetrics().stringWidth(msg);
            int msgHeight = g2.getFontMetrics().getHeight();
            g2.drawString(msg, (getWidth() - msgWidth) / 2, (getHeight() / 2) - msgHeight / 2);

            g2.setFont(new Font("Arial", Font.PLAIN, 18));
            g2.setColor(Color.WHITE);
            String restartMsg = "Presiona R para reiniciar";
            int restartWidth = g2.getFontMetrics().stringWidth(restartMsg);
            g2.drawString(restartMsg, (getWidth() - restartWidth) / 2, (getHeight() / 2) + msgHeight);
        }
    }
}

