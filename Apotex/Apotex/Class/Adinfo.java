package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
public class Adinfo extends JFrame{
	ImageIcon img,logo;
	Font f;
	JPanel mpanel;
	JLabel ul,au,ac,ap;
	String aname,aphn,acode;
	AdHome adh;
	
	public Adinfo(String aname,String aphn,String acode,AdHome adh){
		
		this.aname=aname;
		 this.acode=acode;
		 this.aphn=aphn;
		 this.adh=adh;
		
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setBounds(0,0,300,400);
		this.setTitle("Apotex");
		this.setLocationRelativeTo(null);
		logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 mpanel.setBackground(new Color(0,153,153));
		 
		 img=new ImageIcon(getClass().getResource("picas.jpg"));
		 f= new Font("Times New Roman",Font.BOLD+Font.ITALIC,18);
		 
		 ul=new JLabel("Apotex");
         ul.setBounds(75,20,200,30);
		 ul.setFont(f);
         mpanel.add(ul);
		 
		 au=new JLabel("Admin Name : "+aname);
         au.setBounds(10,50,200,30);
		 au.setFont(f);
         mpanel.add(au);
		 
		 ap=new JLabel("Admin Phone  : "+aphn);
         ap.setBounds(10,100,300,30);
		 ap.setFont(f);
         mpanel.add(ap);
		 
		 ac=new JLabel("Admin Code : "+acode);
         ac.setBounds(10,150,200,30);
		 ac.setFont(f);
         mpanel.add(ac);
		 
		 this.add(mpanel);
		 
	}
	
}