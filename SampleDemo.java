import javax.swing.*;

import javax.swing.plaf.DimensionUIResource;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class SampleDemo extends JFrame implements ActionListener{
	JLabel lb1,lb2,lb3,lb4;
	JPanel p1,p2;
	JButton start;
	public SampleDemo() {
		Container c = getContentPane();
		c.setLayout(new BorderLayout());
		setTitle("Working Area");
		setSize(700, 600);
		p1=new JPanel(new GridLayout(6,1));
		p1.setBackground(Color.GRAY);
		lb1 = new JLabel("Computer University(Meiktila)");
		lb1.setHorizontalAlignment(JLabel.CENTER);
		lb1.setFont(new Font("Arial", Font.BOLD, 30));
		lb1.setForeground(Color.pink);
		lb2 = new JLabel("Mini Project Title: Puzzle Game");
		lb2.setHorizontalAlignment(JLabel.CENTER);
		lb2.setFont(new Font("Arial", Font.BOLD, 25));
		lb2.setForeground(Color.pink);
		lb3 = new JLabel("Mg Min Khant Kyaw");
		lb3.setHorizontalAlignment(JLabel.CENTER);
		lb3.setFont(new Font("Arial", Font.BOLD, 20));
		lb3.setForeground(Color.pink);
		lb4 = new JLabel("2CS-1");
		lb4.setHorizontalAlignment(JLabel.CENTER);
		lb4.setFont(new Font("Arial", Font.BOLD, 20));
		lb4.setForeground(Color.pink);
		p1.add(lb1);
		p1.add(lb2);
		p1.add(lb3);
		p1.add(lb4);
		
		p2=new JPanel();
		p2.setLayout(new FlowLayout());
		p2.setBackground(Color.PINK);
		start=new JButton("START");
		p2.add(start);
		c.add(p1,BorderLayout.CENTER);
		c.add(p2,BorderLayout.SOUTH);
		
		start.addActionListener(this);

		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new SampleDemo().setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==start) {
			setVisible(false);
			new Puzzle().setVisible(true);
		
		}
		
	}
}

