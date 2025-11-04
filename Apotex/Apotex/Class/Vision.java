package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
public class Vision extends JFrame{
	ImageIcon img,logo;
	JPanel mpanel;
	JLabel bg;
	
	public Vision(){
		
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setBounds(0,0,450,350);
		this.setTitle("Apotex");
		this.setLocationRelativeTo(null);
		logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 mpanel.setBackground(new Color(30,144,255));
		 
		 img=new ImageIcon(getClass().getResource("picv.jpg"));
		 
		 bg=new JLabel(img);
         bg.setBounds(0,0,450,350);
         mpanel.add(bg);
		 
		 this.add(mpanel);
		 
	}
	
}