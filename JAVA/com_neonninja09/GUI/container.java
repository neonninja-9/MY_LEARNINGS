
import java.awt.*;
import java.awt.event.*;

public class container extends Frame {
    public container(String titlString){
        this.setTitle(titlString);
        this.setSize(1000, 1000);
        setVisible(true);

    }

    public static void main(String[] args) {
        Label l = new Label("this is a lable");
        l.setAlignment(Label.CENTER);
        Button b = new Button("click me");
        b.setSize(30 ,30);
        container myapp = new container("The main window");
        myapp.add(l);
        // myapp.add(b);

    }
}
