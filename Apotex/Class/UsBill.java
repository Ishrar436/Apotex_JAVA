package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.table.DefaultTableModel;
public class UsBill extends JFrame implements ActionListener{
	
	 JPanel mpanel;
	 JTextArea ta;
	 JButton bac,next;
     JRadioButton r1,r2;
	 ButtonGroup btn;
	 JLabel unl,phnl,addl,payl,thl1,l2,tot,tot2,del;
	 JTable table;
     DefaultTableModel model;
	 JScrollPane tablesc;
	ImageIcon logo;
	 Font f,f1,f2,f3,f4;
	 String []col=new String[]{"Medicine Name","Amount","Total"};
	 String row[]=new String[4];
	 String allmed[];
	 String allmedam[];
	 String allmedpri[];
	 String allmedtot[];
	 int total;
	 JRadioButton bk,cod;
	 String uname,uadd,uphn,upass;
	 Ucart ucart;
	 
	 
	 int x=60;
	  
	
	 public UsBill( String uname,String uadd,String uphn,String[] allmed,String[] allmedam,String allmepri[],String[] allmedtot,int total,Ucart ucart){
		 this.uname=uname;
		 this.uadd=uadd;
		 this.uphn=uphn;
		 this.allmed=allmed;
		 this.allmedam=allmedam;
		 this.allmedtot=allmedtot;
		 this.total=total;
		 this.ucart=ucart;
		 
		 	
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setBounds(0,0,630,420);
		this.setTitle("Apotex");
		this.setLocationRelativeTo(null);
		logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		
		 f= new Font("Times New Roman",Font.ITALIC,16);
		 f1= new Font("Times New Roman",Font.BOLD+Font.ITALIC,22);
		 f2= new Font("Times New Roman",Font.BOLD+Font.ITALIC,18);
		 f3= new Font("Times New Roman",Font.ITALIC,12);
		 f4= new Font("Times New Roman",Font.ITALIC+Font.BOLD,26);
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 mpanel.setBackground(new Color(173,216,230));
		 
		 unl=new JLabel("Name : "+uname);
		 unl.setFont(f1);
		 unl.setBounds(10,20,300,30);
		 mpanel.add(unl);
		 
		 phnl=new JLabel("Phn No : "+uphn);
		 phnl.setFont(f1);
		 phnl.setBounds(10,60,400,30);
		 mpanel.add(phnl);
		 
		 addl=new JLabel("Address : "+uadd);
		 addl.setFont(f1);
		 addl.setBounds(10,100,400,30);
		 mpanel.add(addl);
		 
		 /*thl1=new JLabel("Apotex");
		 thl1.setFont(f4);
		 thl1.setBounds(220,20,300,50);
		 mpanel.add(thl1);*/
		 
		 tot=new JLabel("Med price : "+total +" TAKA");
		 tot.setFont(f2);
		 tot.setBounds(355,50,300,30);
		 mpanel.add(tot);
		 
		 del=new JLabel("Delivery Charge : "+x+" TAKA");
		 del.setFont(f2);
		 del.setBounds(355,90,300,30);
		 mpanel.add(del);
		 
		 tot2=new JLabel("Total  : "+(x+total)+" TAKA");
		 tot2.setFont(f2);
		 tot2.setBounds(355,130,300,30);
		 mpanel.add(tot2);
		 
		 /*l2=new JLabel("For Purchace");
		 l2.setFont(f1);
		 l2.setBounds(50,100,300,30);
		 mpanel.add(l2);*/
		
		 
		 payl=new JLabel("Payment Method");
		 payl.setFont(f2);
		 payl.setBounds(355,180,200,30);
		 mpanel.add(payl);
		 
		 btn = new ButtonGroup();
		 
		 bk=new JRadioButton("Bkash");
		 bk.setBounds(355,210,80,40);
		 bk.setFont(f);
		 btn.add(bk);
		 bk.setBackground(new Color(173,216,230));
		 bk.addActionListener(this);
		 mpanel.add(bk);
		 
		 cod=new JRadioButton("COD");
		 cod.setBounds(450,210,80,40);
		 cod.setFont(f);
		 btn.add(cod);
		 cod.setBackground(new Color(173,216,230));
		 cod.addActionListener(this);
		 mpanel.add(cod);

		 table= new JTable();
		 
		 model= new DefaultTableModel();
		 model.setColumnIdentifiers(col);
		 table.setModel(model);
		 table.setFont(f);
		 table.setSelectionBackground(new Color(204,255,255));
		 table.setBackground(new Color(204,204,255));
		 
		 table.setRowHeight(25);
		 
		
		 tablesc=new JScrollPane(table);
	   	 tablesc.setBounds(0,180,350,200);
		 mpanel.add(tablesc);
		 
		 for(int i=0;i<allmed.length;i++){
	         row[0]=allmed[i];
			 row[1]=allmedam[i];
			 row[2]=allmedtot[i];
			 model.addRow(row);
		}
		
		 
         next=new JButton("NEXT");
		 next.setFont(f3);
		 next.setBackground( new Color(135,206,250));
		 next.setForeground(Color.black);
		 next.setBounds(360,300,70,30);
		 next.addActionListener(this);
		 mpanel.add(next);
		 
		 bac=new JButton("BACK");
		 bac.setFont(f3);
		 bac.setBackground( new Color(135,206,250));
		 bac.setForeground(Color.black);
		 bac.setBounds(490,300,70,30);
		 bac.addActionListener(this);
		 mpanel.add(bac);
         
		 
		 

		 
		 
		 
		
		this.add(mpanel);
	}
	
	public void actionPerformed(ActionEvent e){
		
		
	      if(e.getSource()==next){
			 if(cod.isSelected()){
				 
				 int r=  JOptionPane.showConfirmDialog(null,"Confirm Cash On Delivery"," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
				 if(r==JOptionPane.YES_OPTION){
				      JOptionPane.showMessageDialog(null,"Thank You For The Purchase");
					  UsLogin usl=new UsLogin();
	                  UsRegister usr=new UsRegister();		 
		             UsHome fr=new UsHome(uname,uadd,uphn,usl,usr);
			         dispose();
			         fr.setVisible(true);
				 }
				  
			  }
			  else if(bk.isSelected()){
				 
				     dispose();
				     UsPay fr=new UsPay(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,ucart,this);
				     fr.setVisible(true);
				 }
			 else{
				       JOptionPane.showMessageDialog(null,"Select Payment Method");
			 }
		  }
		 
		 
		 else if(e.getSource()==bac){
			 int r=  JOptionPane.showConfirmDialog(null,"Cart will be deleted"," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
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
