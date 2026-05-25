package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdditionApp extends JFrame implements ActionListener {

    // Component declarations
    JLabel lblNum1, lblNum2, lblResult;
    JTextField txtNum1, txtNum2, txtResult;
    JButton btnAdd;

    // Constructor – sets up the GUI
    public AdditionApp() {
        setTitle("Addition of Two Numbers");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        // Initialise components
        lblNum1   = new JLabel("Enter Number 1:");
        txtNum1   = new JTextField();
        lblNum2   = new JLabel("Enter Number 2:");
        txtNum2   = new JTextField();
        btnAdd    = new JButton("Add");
        lblResult = new JLabel("Result:");
        txtResult = new JTextField();
        txtResult.setEditable(false);

        // Register ActionListener
        btnAdd.addActionListener(this);

        // Add components to the frame
        add(lblNum1);  add(txtNum1);
        add(lblNum2);  add(txtNum2);
        add(btnAdd);   add(new JLabel());
        add(lblResult); add(txtResult);

        setVisible(true);
    }

    // ActionListener implementation
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAdd) {
            try {
                double num1 = Double.parseDouble(txtNum1.getText());
                double num2 = Double.parseDouble(txtNum2.getText());
                double sum  = num1 + num2;
                txtResult.setText(String.valueOf(sum));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric values.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Main method – entry point
    public static void main(String[] args) {
        new AdditionApp();
    }
}
