import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import javax.swing.*;

public class Game {
    private int framecount = 0;
    private int counter = 0;
    private boolean hard = false;

    private JFrame frame = null;
    private JButton button = null;
    private JLabel label = null;
    private Timer timer = null;
    private JFrame gameMenu = null;

    public static boolean hitCorner = false;

    public Game(boolean hard, JFrame gameMenu) {
        this.hard = hard;
        this.gameMenu = gameMenu;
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
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });

        ButtonBounds btnMove = new ButtonBounds(button);

        // callbacks

        ActionListener task = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                framecount += 1;
                label.setText("F: " + Integer.toString(framecount) + "  Score: " + Integer.toString(counter * 10) + " Hit Corner:" + Boolean.toString(hitCorner));
                btnMove.ButtonMove(false);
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

                    counter = 0;
                    gameMenu.setVisible(true);

                    // hopefully picked up by gc?
                    frame.setVisible(false);
                    timer.stop();
                    timer = null;
                    frame = null;
                    button = null;
                    label = null;
                }
            }
        });

    }
}
