package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
public class UsSelection extends JFrame  implements ActionListener{
	JPanel mpanel,p1;
	JLabel bg;
	ImageIcon img1,img2,img3,img4,img5,img6,img7,img8,logo;
	JButton b1,b2,b3,b4,bac;
	Font f,f1,f2,f3,f4;
	 String uname,uadd,uphn,upass; 
	 String allmed[];
	 String allmedam[];
	 String allmedpri[];
	 String allmedtot[];
	 int total;
	 UsHome ushome;
	 
	 
	 public UsSelection(String uname,String uadd,String uphn,String allmed[],String allmedam[],String allmedpri[],String allmedtot[],int total,UsHome ushome){
		this.uname=uname;
		this.uadd=uadd;
		this.uphn=uphn;
		this.allmed=allmed;
		this.allmedam=allmedam;
		this.allmedpri=allmedpri;
		this.allmedtot=allmedtot;
		this.total=total;
		this.ushome=ushome;
		
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(0,0,900,450);
		this.setTitle("Apotex");
		this.setLocationRelativeTo(null);
		logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 mpanel.setBackground(Color.white);
		 
		 f= new Font("Times New Roman",Font.ITALIC,20);
		 f1= new Font("Times New Roman",Font.BOLD+Font.ITALIC,36);
		 f2= new Font("Times New Roman",Font.BOLD+Font.ITALIC,14);
		 f3= new Font("Times New Roman",Font.ITALIC,12);
		 f4= new Font("Times New Roman",Font.ITALIC,10);
		 img1=new ImageIcon(getClass().getResource("pics.jpg"));
		 img5=new ImageIcon(getClass().getResource("picE.jpg"));
		 img6=new ImageIcon(getClass().getResource("picF.jpg"));
		 img7=new ImageIcon(getClass().getResource("picG.jpg"));
		 img8=new ImageIcon(getClass().getResource("picH.jpg"));
		 
		 bg=new JLabel(img1);
         bg.setBounds(0,0,900,450);
         mpanel.add(bg);
		 
		 p1=new JPanel();
         p1.setLayout(null);
		 p1.setBackground(new Color(0,0,0,0));
		 p1.setBounds(0,0,800,380);
		 
		 
		
		 
		 b1=new JButton(img8);
		 b1.setBounds(150,170,70,40);
		 b1.addActionListener(this);
         p1.add(b1);
		 
		 b2=new JButton(img7);
		 b2.setBounds(650,170,70,40);
		 b2.addActionListener(this);
         p1.add(b2);
		 
		 
		
		 
		 b3=new JButton(img6);
		 b3.setBounds(150,230,70,40);
		 b3.addActionListener(this);
         p1.add(b3);
		 
		 
		 b4=new JButton(img5);
		 b4.setBounds(650,230,70,40);
		 b4.addActionListener(this);
         p1.add(b4);
		 
		 bac=new JButton("Back");
		 bac.setFont(f2);
		 bac.setBackground( new Color(0,204,204));
		 bac.setForeground(Color.black);
		 bac.setBounds(400,200,70,30);
		 bac.addActionListener(this);
         p1.add(bac);
		 
		 bg.add(p1);
		 
		 this.add(mpanel);
		
		
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource()==b1){
		     UsMedBuy fr=new UsMedBuy(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,this);
			 dispose();
			 fr.setVisible(true);
		 }
		 else if(e.getSource()==b2){
		     UsSyrupBuy fr=new UsSyrupBuy(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,this);
			 dispose();
			 fr.setVisible(true);
		 }
		 else if(e.getSource()==b3){
		     UsCreamBuy fr=new UsCreamBuy(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,this);
			 dispose();
			 fr.setVisible(true);
		 }
		 else if(e.getSource()==b4){
		     UsOtherBuy fr=new UsOtherBuy(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,this);
			 dispose();
			 fr.setVisible(true);
		 }
		 else if(e.getSource()==bac){
			 int r=  JOptionPane.showConfirmDialog(null,"Cart will be cleared"," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
			     if(r==JOptionPane.YES_OPTION){
					 UsLogin usl=new UsLogin();
	                 UsRegister usr=new UsRegister();		 
		             UsHome fr=new UsHome(uname,uadd,uphn,usl,usr);
			         dispose();
			         fr.setVisible(true);
				 }
		 }
	 }
	
	
	
	
	


}