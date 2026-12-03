import javax.swing.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("PawPal");
        frame.setContentPane(new PawPal().MainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
