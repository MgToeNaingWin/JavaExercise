import javax.swing.*;
 import java.awt.*;
 public class Ch14GridLayoutDemo extends JFrame {
 JButton b1, b2, b3, b4;
 public Ch14GridLayoutDemo() {
 setTitle("GridLayout Demo");
 setSize(400, 300);
 // define layout manager
 Container c = getContentPane();
 c.setLayout(new GridLayout(2,2));
 b1 = new JButton("Button1");
 b2 = new JButton("Button2");
 b3 = new JButton("Button3");
 b4 = new JButton("Button4");
 b1.setSize(100, 100);
 // add components to container
 c.add(b1);
 c.add(b2);
 c.add(b3);
 c.add(b4);
 }
 public static void main(String[] args) {
 new Ch14GridLayoutDemo().setVisible(true);
 }
 }