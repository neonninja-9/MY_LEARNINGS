import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentForm extends JFrame implements ActionListener {
    JTextField tName, tRoll, tBranch, tMobile;
    JButton bSubmit, bReset;

    public StudentForm() {
        setTitle("Student Registration Form");
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Name:"));
        tName = new JTextField();
        add(tName);

        add(new JLabel("Roll Number:"));
        tRoll = new JTextField();
        add(tRoll);

        add(new JLabel("Branch:"));
        tBranch = new JTextField();
        add(tBranch);

        add(new JLabel("Mobile Number:"));
        tMobile = new JTextField();
        add(tMobile);

        bSubmit = new JButton("Submit");
        bReset = new JButton("Reset");
        add(bSubmit);
        add(bReset);

        bSubmit.addActionListener(this);
        bReset.addActionListener(this);

        setSize(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bSubmit) {
            JOptionPane.showMessageDialog(this, "Student Details Submitted Successfully!");
        } else if (e.getSource() == bReset) {
            tName.setText("");
            tRoll.setText("");
            tBranch.setText("");
            tMobile.setText("");
        }
    }

    public static void main(String[] args) {
        new StudentForm();
    }
}
