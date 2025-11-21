/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamesnake;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Snake MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GameModel model = new GameModel(30, 20);
        GamePanel panel = new GamePanel(model);
        GameController controller = new GameController(model, panel);

        add(panel);
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);

        SwingUtilities.invokeLater(() -> {
            panel.requestFocusInWindow();
            controller.start();
        });
    }
}

