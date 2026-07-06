import javax.swing.*;
import java.awt.*;

public class test{
    public static void main(String[] args){
        JFrame frame = new JFrame("Layout example");
        frame.setSize(1000, 1000);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton northbtn = new JButton("i am north");
        northbtn.setSize(40 ,40);
        frame.add(northbtn , BorderLayout.NORTH);

        JPanel btPanel = new JPanel();
        btPanel.setLayout(new GridLayout());

        JButton btn1 = new JButton("1");
        JButton btn2 = new JButton("2");
        JButton btn3 = new JButton("3");
        JButton btn4 = new JButton("4");

        btPanel.add(btn1);
        btPanel.add(btn2);
        btPanel.add(btn3);
        btPanel.add(btn4);

        frame.add(btPanel, BorderLayout.CENTER);

        frame.setVisible(true);


    }
}
