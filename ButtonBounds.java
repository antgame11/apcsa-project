import javax.swing.*;

public class ButtonBounds {
    public int buttonx = 100;
    public int buttony = 100;
    private int buttonincx = 5;
    private int buttonincy = 5;
    private JButton button = null;
    public ButtonBounds(JButton button) {
        this.button = button;
    }

    public void ButtonMove(boolean force) {
        // really terrible bounds logic
        if (buttonx + buttonincx + 60 > 500 || force) {
            buttonincx = (int) (Math.random() * 20 + 1) * -1;
        }
        if (buttonx + buttonincx < 0 && !force) {
            buttonincx = (int) (Math.random() * 20 + 1);
        }
        if (buttony + buttonincy + 65 > 500 || force) {
            buttonincy = (int) (Math.random() * 20 + 1) * -1;
        }
        if (buttony + buttonincy < 0 && !force) {
            buttonincy = (int) (Math.random() * 20 + 1);
        }
        buttonx += buttonincx;
        buttony += buttonincy;
        button.setBounds(buttonx,buttony,60,60);
    }

    public void ButtonRandomize() {
        buttonx = (int) (Math.random() * 400 + 60);
        buttony = (int) (Math.random() * 400 + 60);
        this.ButtonMove(true);
    }

}
