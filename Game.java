// ✔ You must utilize at least one class to represent aspects of the game
// ✔ The class must have at least one instance variable
// ✔ one constructor
// ✔ one accessor or mutator
// ✔ at least one "special" method that is called in the program execution
// ✔ one loop and conditional

import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import javax.swing.*;

public class Game {

    // instance variables
    private int framecount = 0;
    private int counter = 0;
    private boolean hard = false;
    private int speedMultiplier = 1;

    private JFrame frame = null;
    private JButton button = null;
    private JLabel label = null;
    private Timer timer = null;
    private JFrame gameMenu = null;


    // constructor with params
    public Game(JFrame gameMenu) {
        this.gameMenu = gameMenu;
    }

    // default constructor
    public Game() {
        this.hard = false;
        this.gameMenu = null;
    }

    public void startGame() {

        frame = new JFrame("Box: Game");
        button = new JButton();
        label = new JLabel();

        // frame time and score label
        label.setBounds(0, 490, 500, 40);
        label.setFont(new Font(null, 0, 20));
        label.setForeground(new Color(255, 255, 255));
        label.setBackground(new Color(0, 0, 0));
        label.setOpaque(true);

        // red button
        button.setBackground(new Color(255,0,0));
        button.setBounds(50,100,40,20);
        button.getInputMap().put(KeyStroke.getKeyStroke("SPACE"), "none");

        // game frame
        frame.setLayout(null);
        frame.setVisible(true);
        frame.add(button);
        frame.add(label);
        frame.setResizable(false);
        frame.setSize(500,560);
        frame.setLocationRelativeTo(null);
        Start.autoKill(frame);


        ButtonBounds btnMove = new ButtonBounds(button);

        // callbacks
        ActionListener task = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                framecount += 1;
                label.setText("F: " + Integer.toString(framecount) + "  Score: " + Integer.toString(getScore()));

                // loop
                for (int i = 0; i < speedMultiplier; i++) {
                    btnMove.ButtonMove(false);
                }

                if (hard == true) {
                    frame.setLocation(btnMove.buttonx,btnMove.buttony);
                    frame.setSize(500, 560);
                } else {
                    frame.setSize(500, 560);
                }
            }
        };

        timer = new Timer(30,task);
        timer.start();
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                btnMove.ButtonRandomize();
                counter += 1;
            }
        });

        frame.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (framecount > 60) {
                    cleanup();
                    gameMenu.setVisible(true);
                }
            }
        });

    }

    // accessor
    public int getScore() {
        return counter * 10;
    }

    // mutator
    public void setHardMode(boolean hard) {
        this.hard = hard;
    }

    private void cleanup() {
        // no more memory leak
        if (timer != null) {
            timer.stop();
        }
        frame.setVisible(false);
        frame.dispose();
        frame = null;
        button = null;
        label = null;
        timer = null;
        System.gc(); // actually works???
    }

}