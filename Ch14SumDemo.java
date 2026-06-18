import javax.swing.*;
 import java.awt.*;
 import java.awt.event.ActionEvent;
 import java.awt.event.ActionListener;
 public class Ch14SumDemo extends JFrame implements ActionListener {



JLabel lb1, lb2, lb3;
JTextField txt1, txt2, txt3;
JButton sumBtn, subBtn, mulBtn ,divBtn;
public Ch14SumDemo() {
setTitle("Calculation");
setSize(300, 200);
Container c = getContentPane();
c.setLayout(new GridLayout(5, 2));
lb1 = new JLabel("Number 1");
lb2 = new JLabel("Number 2");
lb3 = new JLabel("Answer");
txt1 = new JTextField();
txt2 = new JTextField();
txt3 = new JTextField();
sumBtn = new JButton("+");
subBtn = new JButton("-");
mulBtn = new JButton("*");
divBtn = new JButton("/");

c.add(lb1);
c.add(txt1);
c.add(lb2);
c.add(txt2);
c.add(lb3);
c.add(txt3);
c.add(sumBtn);
c.add(subBtn);
c.add(mulBtn);
c.add(divBtn);
sumBtn.addActionListener(this);
subBtn.addActionListener(this);
mulBtn.addActionListener(this);
divBtn.addActionListener(this);
}

public static void main(String[] args) {
new Ch14SumDemo().setVisible(true);
}

@Override
public void actionPerformed(ActionEvent e) {
int n1, n2;
n1 = Integer.parseInt(txt1.getText());
n2 = Integer.parseInt(txt2.getText());
if (e.getSource() == sumBtn) {
int n3 = n1 + n2;
txt3.setText(String.valueOf(n3));
}
if (e.getSource() == subBtn) {
int n3 = n1 - n2;
txt3.setText(String.valueOf(n3));
}
if (e.getSource() == mulBtn) {
int n3 = n1 * n2;
txt3.setText(String.valueOf(n3));
}
if (e.getSource() == divBtn) {
    int n4 = n1 / n2;
    txt3.setText(String.valueOf(n4));
    }
}
} 
