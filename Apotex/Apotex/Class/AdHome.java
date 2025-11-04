package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
public class AdHome extends JFrame implements ActionListener{
	JPanel mpanel,p1;
	JLabel bg;
	ImageIcon img,logo;
	Font f,f1,f2,f3,f4;
	JButton bro,log,info,asb,spb,vib;
	JLabel upl1,upl2,upl3,upl4,upl5,bl;
	String AMedName[];
	 String AMedPrice[];
	 String BMedName[];
	 String BMedPrice[];
	 String CMedName[];
	 String CMedPrice[];
	 String DMedName[];
	 String DMedPrice[];
	
	 String aname,acode,aphn; 
	 AdLogin ad;
	 public AdHome(String aname,String aphn,String acode,String AMedName[],String AMedPrice[],String BMedName[],String BMedPrice[],String CMedName[],String CMedPrice[],String DMedName[],String DMedPrice[],AdLogin ad){
		 this.aname=aname;
		 this.acode=acode;
		 this.aphn=aphn;
		 this.AMedName=AMedName;
		 this.AMedPrice=AMedPrice;
		 this.BMedName=BMedName;
		 this.BMedPrice=BMedPrice;
		 this.CMedName=CMedName;
		 this.CMedPrice=CMedPrice;
		 this.DMedName=DMedName;
		 this.DMedPrice=DMedPrice;
		 this.ad=ad;
		 
		 this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(0,0,800,450);
		this.setTitle("Apotex");
		this.setLocationRelativeTo(null);
		logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 mpanel.setBackground(new Color(30,144,255));
		 
		 f= new Font("Times New Roman",Font.ITALIC,20);
		 f1= new Font("Times New Roman",Font.BOLD+Font.ITALIC,36);
		 f2= new Font("Times New Roman",Font.BOLD+Font.ITALIC,14);
		 f3= new Font("Times New Roman",Font.ITALIC,12);
		 f4= new Font("Times New Roman",Font.ITALIC,10);
		 img=new ImageIcon(getClass().getResource("Picah.jpg"));
		 
		 bg=new JLabel(img);
         bg.setBounds(0,0,800,450);
         mpanel.add(bg);
		 
		 p1=new JPanel();
         p1.setLayout(null);
		 p1.setBackground(new Color(0,0,0,0));
		 p1.setBounds(0,0,700,350);
		 
		 upl1 =new JLabel(" APOTEX ");
         upl1.setFont(f1);
         upl1.setBounds(30,20,300,50);
         p1.add(upl1);
		 
		 upl2 =new JLabel(" Your friendly drugstore ");
         upl2.setFont(f);
         upl2.setBounds(110,70,250,30);
         p1.add(upl2);
		 
		 upl3 =new JLabel("Admin :"+aname);
         upl3.setFont(f);
         upl3.setBounds(30,100,300,30);
         p1.add(upl3);
		 
		 upl4 =new JLabel("Code :"+acode);
         upl4.setFont(f);
         upl4.setBounds(30,130,300,30);
         p1.add(upl4);
		 
		 
		 
		 upl5 =new JLabel("Admin Panel  ");
         upl5.setFont(f1);
         upl5.setBounds(150,180,300,30);
         p1.add(upl5);
		 
		 bro=new JButton("Panel");
		 bro.setFont(f2);
		 bro.setBackground( new Color(0,204,204));
		 bro.setForeground(Color.black);
		 bro.setBounds(200,220,80,30);
		 bro.addActionListener(this);
         p1.add(bro);
		 
		 
		 
		 log=new JButton("Logout");
		 log.setFont(f3);
		 log.setBackground( new Color(0,204,204));
		 log.setForeground(Color.black);
		 log.setBounds(600,10,70,30);
		 log.addActionListener(this);
         p1.add(log);
		 
		 info=new JButton("INFO");
		 info.setFont(f3);
		 info.setBackground( new Color(0,204,204));
		 info.setForeground(Color.black);
		 info.setBounds(500,10,70,30);
		 info.addActionListener(this);
         p1.add(info);
		 
		 
		 asb=new JButton("About Us");
		 asb.setFont(f3);
		 asb.setBackground( new Color(0,204,204));
		 asb.setForeground(Color.black);
		 asb.setBounds(20,320,90,30);
		 asb.addActionListener(this);
         p1.add(asb);
		
		 
		 vib=new JButton("Vision");
		 vib.setFont(f3);
		 vib.setBackground( new Color(0,204,204));
		 vib.setForeground(Color.black);
		 vib.setBounds(170,320,90,30);
		 vib.addActionListener(this);
         p1.add(vib);
		 
		 
		 spb=new JButton("Support");
		 spb.setFont(f3);
		 spb.setBackground( new Color(0,204,204));
		 spb.setForeground(Color.black);
		 spb.setBounds(320,320,90,30);
		 spb.addActionListener(this);
         p1.add(spb);
		 
		 
		 bg.add(p1);
		 this.add(mpanel);
		 
		
	 }
	
	public void actionPerformed(ActionEvent e){
		if(e.getSource()==log){
			int r=  JOptionPane.showConfirmDialog(null,"Confirm Logout" ," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
			     if(r==JOptionPane.YES_OPTION){
					 MainPanel fr=new MainPanel();
					 dispose();
					 fr.setVisible(true);
				 }
			
		}
		else if(e.getSource()==bro){
			AdSelection fr=new AdSelection(aname,aphn,acode,AMedName,AMedPrice,BMedName,BMedPrice,CMedName,CMedPrice,DMedName,DMedPrice,this);
			dispose();
			fr.setVisible(true);
		}
		else if(e.getSource()==asb){
			AboutUs fr= new AboutUs();
			fr.setVisible(true);
		}
		else if(e.getSource()==vib){
			Vision fr= new Vision();
			fr.setVisible(true);
		}
		else if(e.getSource()==spb){
			Support fr= new Support();
			fr.setVisible(true);
		}
		else if(e.getSource()==info){
			Adinfo fr= new Adinfo(aname,aphn,acode,this);
			fr.setVisible(true);
		}
		
	}
	
	
	
	
}