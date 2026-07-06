import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class MouseTracker extends JFrame {
    JLabel txt;

    public MouseTracker(String title) {
        setTitle(title);
        setSize(3000, 4000);
        setLayout(null); // Set layout to null for absolute positioning
        txt = new JLabel();
        txt.setSize(100 , 100);
        txt.setLocation(10, 10); // Set initial location for the label
        add(txt);
        addMouseListener(new MouseAdapter() {
            // @Override
            // public void mouseEntered(MouseEvent e) {
            // txt.setText("Mouse Entered at: " + e.getX() + " , " + e.getY());
            // }
        });
        addMouseMotionListener(new MouseAdapter() {
            public void mouseDragged(MouseEvent e) {
                txt.setText("Mouse at: " + e.getX() + " , " + e.getY());
            }
        });
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    public static void main(String[] args) {
        new MouseTracker("Mouse Tracker");
    }
}
