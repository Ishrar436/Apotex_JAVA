package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.table.DefaultTableModel;
public class UsPay extends JFrame implements ActionListener{
	JPanel mpanel;
	Font f,f1,f2,f3;
	JLabel phnl,pinl,ul;
	JTextField phntf;
	JButton con,bac;
	JPasswordField pintf;
	ImageIcon img,logo;
	 String allmed[];
	 String allmedam[];
	 String allmedpri[];
	 String allmedtot[];
	 String uname,uadd,uphn,upass;
	 int total;
	 UsBill usc;
	 Ucart ucart;
	 
	
	public UsPay(String uname,String uadd,String uphn,String[] allmed,String[] allmedam,String allmedpri[],String[] allmedtot,int total,Ucart ucart,UsBill usc){
		this.uname=uname;
		this.uadd=uadd;
		this.uphn=uphn;
		this.allmed=allmed;
		 this.allmedam=allmedam;
		 this.allmedtot=allmedtot;
		 this.total=total;
		this.usc=usc;
		this.ucart=ucart;
		
		
		
		 this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		 this.setBounds(0,0,610,420);
		 this.setTitle("Apotex");
		 this.setLocationRelativeTo(null);
		 logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		 
		  f= new Font("Times New Roman",Font.ITALIC,16);
		 f1= new Font("Times New Roman",Font.BOLD+Font.ITALIC,28);
		 f2= new Font("Times New Roman",Font.BOLD+Font.ITALIC,18);
		 f3= new Font("Times New Roman",Font.ITALIC,10);
		 img=new ImageIcon(getClass().getResource("pic13.png"));
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 mpanel.setBackground(new Color(173,216,230));
		 
		 ul=new JLabel(img);
		 ul.setBounds(0,0,610,135);
		 mpanel.add(ul);
		 
		 phnl=new JLabel("Phone No : ");
		 phnl.setFont(f1);
		 phnl.setBounds(50,170,150,30);
		 mpanel.add(phnl);
		 
		 pinl=new JLabel("PIN : ");
		 pinl.setFont(f1);
		 pinl.setBounds(50,270,150,30);
		 mpanel.add(pinl);
		 
		 phntf =new JTextField();
         phntf.setBounds(220,170,200,50);
		 phntf.setFont(f2);
		 phntf.setBackground(new Color(0,191,255));
         mpanel.add(phntf);
		 
		 pintf =new JPasswordField();
         pintf.setBounds(220,270,200,50);
		 pintf.setFont(f2);
		 pintf.setBackground(new Color(0,191,255));
         mpanel.add(pintf);
		 
		 con=new JButton("Confirm");
		 con.setFont(f);
		 con.setBackground(new Color(135,206,250));
	     con.setForeground(Color.black);
	     con.setBounds(450,170,100,40);
		 con.addActionListener(this);
		 mpanel.add(con);
		 
		 bac=new JButton("Back");
		 bac.setFont(f);
		 bac.setBackground(new Color(135,206,250));
	     bac.setForeground(Color.black);
	     bac.setBounds(450,270,100,40);
		 bac.addActionListener(this);
		 mpanel.add(bac);
		 
		
		 
		 this.add(mpanel);
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource()==con){
			
				String p1=phntf.getText().toString();
				String p2=pintf.getText().toString();
				if(p1.isEmpty()|| p2.isEmpty()){
					JOptionPane.showMessageDialog(null,"Enter Phn no or pin");
				}
				else{
					try{
						
				         long l=Long.parseLong(p1);
				         int l2=Integer.parseInt(p2);
						 JOptionPane.showMessageDialog(null,"Thank you for purchase");
						 UsLogin usl=new UsLogin();
	                     UsRegister usr=new UsRegister();		 
		                 UsHome fr=new UsHome(uname,uadd,uphn,usl,usr);
						 dispose();
						 fr.setVisible(true);
					}
					catch(NumberFormatException ex){
					 
					     JOptionPane.showMessageDialog(null,"Invalid Input");
					     phntf.setText("");
					     pintf.setText("");
				    
			         }
					
				}
			
		 }
		 else if(e.getSource()==bac){
			    
			
			 UsBill fr =new UsBill(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,ucart);
			  dispose();
			 fr.setVisible(true);
				
		}
	}
	
	
}