package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
public class Usinfo extends JFrame{
	ImageIcon img,logo;
	Font f;
	JPanel mpanel;
	JLabel ul,au,ac,ap;
	String uname,uphn,uadd;
	UsHome ush;
	
	public Usinfo(String uname,String uadd,String uphn,UsHome ush){
		
		this.uname=uname;
		 this.uadd=uadd;
		 this.uphn=uphn;
		 this.ush=ush;
		
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setBounds(0,0,300,400);
		this.setTitle("Apotex");
		this.setLocationRelativeTo(null);
		logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 mpanel.setBackground(new Color(173,216,230));
		 
		 img=new ImageIcon(getClass().getResource("picas.jpg"));
		 f= new Font("Times New Roman",Font.BOLD+Font.ITALIC,18);
		 
		 ul=new JLabel("Apotex");
         ul.setBounds(75,20,200,30);
		 ul.setFont(f);
         mpanel.add(ul);
		 
		 au=new JLabel("User Name : "+uname);
         au.setBounds(10,50,200,30);
		 au.setFont(f);
         mpanel.add(au);
		 
		 ap=new JLabel("User Phone  : "+uphn);
         ap.setBounds(10,100,300,30);
		 ap.setFont(f);
         mpanel.add(ap);
		 
		 ac=new JLabel("User Address : "+uadd);
         ac.setBounds(10,150,300,30);
		 ac.setFont(f);
         mpanel.add(ac);
		 
		 this.add(mpanel);
		 
	}
	
}