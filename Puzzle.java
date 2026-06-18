package mini.pro;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.*;

public class Puzzle extends JFrame implements ActionListener {
	JButton btn,btnCheck;
	JPanel p1;
	JTextField txt1;
	JTextArea ta;
	JLabel lb1,lbresult;
	ArrayList<String> wlist=new ArrayList<String>();
	ArrayList<String> wcount=new ArrayList<String>();
	public Puzzle() {
		Container c = getContentPane();
		c.setLayout(new GridLayout(6,1));
		setTitle("Puzzle Game");
		setSize(400, 300);
		setLocation(200,200);
		setVisible(true);
		ta=new JTextArea();
		// Create a Font object with bold style and size 16
        Font boldFont = new Font(ta.getFont().getName(), Font.BOLD, 16);
        // Set the bold font to the JTextArea
        ta.setFont(boldFont);
		txt1=new JTextField();
		lb1=new JLabel("Your Score");
		lbresult=new JLabel("0");
		btn=new JButton("Start Spelling Game");
		btnCheck=new JButton("Check");
		
		c.add(ta);
		c.add(txt1);
		c.add(lb1);
		c.add(lbresult);
		c.add(btn);
		c.add(btnCheck);
		
		btn.addActionListener(this);
		btnCheck.addActionListener(this);
		
	}

	public static void main(String[] args) {
		new Puzzle().setVisible(true);

	}
	void game(String words) {
		int won=0,fail=0;
		String str1=words.substring(0,words.length()/2);
		String str2=words.substring(words.length()/2,words.length());
		ta.setText(" ");
		for(int i=0;i<str2.length();i++) 
				ta.append(str2.charAt(i)+ "   ");
				
			
		
		for(int i=0;i<str1.length();i++) 
			ta.append(str1.charAt(i)+ "   ");
			
					
				
			
		
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Random random=new Random();
		String words[]= {"book","apple","please","peace","free","hurry","morning","MgToeNaingWin","done"};
		if(e.getSource()==btn) {
			int ran=random.nextInt(words.length);
			wlist.add(words[ran]);
			game(words[ran]);
		}
		if(e.getSource()==btnCheck)
			CheckSpelling(wlist.get(0),txt1.getText());
		
	}

	private void CheckSpelling(String words,String text) {
		System.out.println(words);
		if(words.equals(text)) {
			JOptionPane.showMessageDialog(this,"Congratulation Your are So Genious Man! Try Next Word");
			ta.setText("");
			txt1.setText("");
			wlist.clear();
			wcount.add(words);
			int size=wcount.size();
			lbresult.setText(String.valueOf(size));
		}
		if(!words.equals(text)) {
			JOptionPane.showMessageDialog(this, "Incorrect, Try again! Correct word is "+words,"Error Message",JOptionPane.ERROR_MESSAGE);
			ta.setText("");
			txt1.setText("");
			wlist.clear();
			}
		
	}

}
