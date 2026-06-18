import java.awt.Color;
 import java.awt.Container; 
import java.awt.GridLayout;
 import javax.swing.*;
 import javax.swing.border.Border; 
public class MenuDemo extends JFrame{ 
JMenu menu1,menu2,menu3;
 JMenuItem submenu1,submenu2,submenu3,submenu4;  
public MenuDemo(){
 setSize(500,400);
 setTitle("JMenuandJMenuItemExample");
 JMenuBar mb=new JMenuBar(); 
mb.setBackground(Color.lightGray);  
menu1=new JMenu("File");
 menu2=new JMenu("Edit"); 
menu3=new JMenu("Source"); 
submenu1=new JMenuItem("New");
 submenu2=new JMenuItem("Open File"); 
submenu3=new JMenuItem("Copy"); 
submenu4=new JMenuItem("Paste"); 
menu1.add(submenu1); 
menu1.add(submenu2); 
menu2.add(submenu3); 
menu2.add(submenu4);
 mb.add(menu1); 
mb.add(menu2); 
mb.add(menu3); 
this.setJMenuBar(mb);
 }
 public static void main(String[] args){
 new MenuDemo().setVisible(true);
 }
}