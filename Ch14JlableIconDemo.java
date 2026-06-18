import javax.swing.*;
import javax.swing.plaf.DimensionUIResource;
import java.awt.*;
public class Ch14JlableIconDemo extends JFrame {
JLabel lblimage, lblimage1, lbl;
public Ch14JlableIconDemo() {
Container c = getContentPane();
c.setLayout(null);
setTitle("Image icon Demo");
setSize(500, 400);
lbl = new JLabel("Welcome to Computer University");
lbl.setBounds(150, 10, 300, 50);
// first icon
lblimage = new JLabel(new 
ImageIcon("./AA.jpg"));
lblimage.setSize(new DimensionUIResource(400, 
250));
lblimage.setBounds(200, 50, 400, 250);
// second icon
lblimage1 = new JLabel(new 
ImageIcon("./IMG_5591.PNG"));
lblimage1.setSize(new 
DimensionUIResource(400, 250));
lblimage1.setBounds(20, 320, 400, 300);
c.add(lbl);
c.add(lblimage);
c.add(lblimage1);
setVisible(true);
}
public static void main(String[] args) {
// TODO Auto-generated method stub
new Ch14JlableIconDemo();
}
}
