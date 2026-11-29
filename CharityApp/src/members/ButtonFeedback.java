package members;

import java.awt.Color;
import javax.swing.ButtonModel;
import javax.swing.JButton;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/*
 * ButtonFeedback.java
 *
 * Rev 1
 *
 * 29/11/2026
 *
 * @reference Written with GenAI help; the listener is written like the one in the class example
 *            AppGUI.java (GUIexampleShop)
 * @author Isabelly Berlezi, 25118935
 *
 */
// Gives the flat buttons on my screens hover and click feedback: a button changes colour a little when
// the mouse is over it and more while it is pressed, then goes back to the colour set in the GUI Builder.
public class ButtonFeedback {

    // adds the feedback to one button; its own colour is read here, so the colours stay in the GUI Builder
    public static void add(JButton button) {
        Color normal = button.getBackground();
        Color hover = shade(button, 0.2);   // 20% of the way to white or black
        Color pressed = shade(button, 0.4); // 40% of the way
        // like the ActionListener in AppGUI hears clicks, a ChangeListener hears every change to the button
        button.addChangeListener(new ChangeListener() {
            // checks what the mouse is doing to the button and shows the matching colour
            @Override
            public void stateChanged(ChangeEvent e) {
                ButtonModel state = button.getModel();
                if (state.isPressed() && state.isArmed()) { // pressed, with the mouse still on it
                    button.setBackground(pressed);
                } else if (state.isRollover()) {           // the mouse is over it
                    button.setBackground(hover);
                } else {
                    button.setBackground(normal);
                }
            }
        });
    }

    // moves the button's colour part of the way to white, or to black when its text is the lighter
    // colour, so the text always stays easy to read
    private static Color shade(JButton button, double amount) {
        Color colour = button.getBackground();
        Color text = button.getForeground();
        Color target = Color.WHITE;
        if (text.getRed() + text.getGreen() + text.getBlue() > colour.getRed() + colour.getGreen() + colour.getBlue()) {
            target = Color.BLACK;
        }
        int red = (int) Math.round(colour.getRed() + (target.getRed() - colour.getRed()) * amount);
        int green = (int) Math.round(colour.getGreen() + (target.getGreen() - colour.getGreen()) * amount);
        int blue = (int) Math.round(colour.getBlue() + (target.getBlue() - colour.getBlue()) * amount);
        return new Color(red, green, blue);
    }
}
