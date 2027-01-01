package JInterface;

import javax.swing.JButton;
import java.awt.Font;

public class Button extends JButton{
    public Button(String caption){
        super(caption);
        setFont(new Font("arial", Font.PLAIN, 14));
        setFocusPainted(false);
    }

    public Button(String caption, int w, int h){
        super(caption);
        setFont(new Font("arial", Font.PLAIN, 14));
        setFocusPainted(false);
        setSize(w,h);
    }
}
