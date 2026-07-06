import javax.swing.*;
import java.awt.Frame;
import java.awt.event.*;

class Todo extends Frame {
    Todo(String title) {
        this.setTitle(title);
        this.setSize(720, 720);
        this.setLayout(null);
        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        this.setVisible(true);

    }

}

public class Main {
    public static void main(String[] args) {
        Todo myApp = new Todo("My Todo App");
        JTextArea newTodo = new JTextArea();
        JButton Add = new JButton("Add");
        JPanel todoList = new JPanel();

        Add.setBounds(260, 50, 80, 30);
        todoList.setBounds(50, 100, 600, 500);
        todoList.setLayout(new BoxLayout(todoList, BoxLayout.Y_AXIS));
        Add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String task = newTodo.getText();
                if (!task.isEmpty()) {
                    JLabel taskLabel = new JLabel("- " + task);
                    todoList.add(taskLabel);
                    newTodo.setText("");
                    todoList.revalidate();
                    todoList.repaint();
                }
            }
        });

        newTodo.setBounds(50, 50, 200, 30);
        myApp.add(newTodo);
        myApp.add(Add);
        myApp.add(todoList);
    }
}
