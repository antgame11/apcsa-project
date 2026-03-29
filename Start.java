import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Start {

    private static Game game = null;

    public static void main(String[] args) {
        JFrame gameMenu = new JFrame("Box: Menu");
        JLabel gameInfo = new JLabel("<html>Box game, press the red moving square, dont click the background or you lose.</html>");
        JButton gameStart = new JButton("Start Game");
        JCheckBox hardMode = new JCheckBox("Hard Mode");

        // game info

        gameInfo.setBounds(25,70,500, 120);
        gameInfo.setHorizontalAlignment(SwingConstants.CENTER);
        gameInfo.setFont(new Font(null, 0, 30));

        // game start button
        gameStart.setBounds(140,240,200, 40);

        hardMode.setBounds(140,290,200, 40);

        // game menu

        gameMenu.setLayout(null);
        gameMenu.setSize(500, 500);
        gameMenu.setResizable(false);
        gameMenu.setLocationRelativeTo(null);
        gameMenu.add(gameInfo);
        gameMenu.add(gameStart);
        gameMenu.add(hardMode);
        gameMenu.setVisible(true);
        gameMenu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // callbacks

        


        gameStart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                game = new Game(hardMode.isSelected(), gameMenu);
                game.startGame();
                gameMenu.setVisible(false);
            }
        });

        // Game.startGame(true);
    }
}
