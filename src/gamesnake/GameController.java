/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamesnake;

import javax.swing.Timer;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameController {
    private GameModel model;
    private GamePanel view;
    private Timer timer;
    private int delay = 120;

    public GameController(GameModel model, GamePanel view) {
        this.model = model;
        this.view = view;

        setupKeyBindings();

        timer = new Timer(delay, e -> {
            model.update();
            view.repaint();
        });
    }

    public void start() {
        timer.start();
    }

    private void setupKeyBindings() {
        view.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:  model.setDirection(Direction.LEFT);  break;
                    case KeyEvent.VK_RIGHT: model.setDirection(Direction.RIGHT); break;
                    case KeyEvent.VK_UP:    model.setDirection(Direction.UP);    break;
                    case KeyEvent.VK_DOWN:  model.setDirection(Direction.DOWN);  break;
                    case KeyEvent.VK_R:
                        if (!model.isRunning()) {
                            model.restart();
                            view.requestFocusInWindow();
                        }
                        break;
                }
            }
        });
    }
}

