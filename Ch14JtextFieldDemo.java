import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import java.awt.*;
public class Ch14JtextFieldDemo extends JFrame{
JLabel lb1,lb2;
JTextField txt1,txt2;
public Ch14JtextFieldDemo() {
setSize(500,400);
setTitle("JTextField Demo");
Container c=getContentPane();
c.setLayout(new GridLayout(10,2));
lb1=new JLabel("Login Name");
lb2=new JLabel("Password");
txt1=new JTextField("Smith");
txt2=new JPasswordField("smt123");
txt2.setForeground(Color.RED);
txt1.setForeground(Color.RED);
c.add(lb1);
c.add(txt1);
c.add(lb2);
c.add(txt2);
setVisible(true);
}
public static void main(String[] 
args) {
// TODO Auto-generated method stub
new Ch14JtextFieldDemo();
}
}
