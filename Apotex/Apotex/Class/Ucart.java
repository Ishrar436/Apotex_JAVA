package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.table.DefaultTableModel;
public class Ucart extends JFrame implements ActionListener ,ChangeListener{
	
	JPanel mpanel;
	JTable table;
     DefaultTableModel model;
	 JScrollPane tablesc;
	 JButton cng,dlt,con,bac;
	 JLabel medl,prl,amol,totlb;
	 JSpinner sp1;
	 ImageIcon logo;
	 Font f,f1,f2,f3,f4;
	 String []col=new String[]{"Item","Price(1p)","Amount","Total"};
	 String row[]=new String[4];
	 String uname,uadd,uphn,upass; 
	 String allmed[];
	 String allmedam[];
	 String allmedpri[];
	 String allmedtot[];
	 int total;
	 UsMedBuy usm;
	 UsSyrupBuy ussy;
	 UsCreamBuy uscc;
	 UsOtherBuy uso;
	 String itma;
	 
	 
	 public Ucart(String uname,String uadd,String uphn,String allmed[],String allmedam[],String allmedpri[],String allmedtot[],int total,UsMedBuy usm,UsSyrupBuy ussy,UsCreamBuy uscc,UsOtherBuy uso){
		 this.uname=uname;
		this.uadd=uadd;
		this.uphn=uphn;
		this.allmed=allmed;
		this.allmedam=allmedam;
		this.allmedpri=allmedpri;
		this.allmedtot=allmedtot;
		this.total=total;
		this.usm=usm;
		this.ussy=ussy;
		this.uscc=uscc;
		this.uso=uso;
		 
		 this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		 this.setBounds(0,0,650,450);
		 this.setTitle("Apotex");
		 this.setLocationRelativeTo(null);
		 logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 mpanel.setBackground(new Color(173,216,230));
		 
		 f= new Font("Times New Roman",Font.BOLD+Font.ITALIC,20);
		 f1= new Font("Times New Roman",Font.BOLD+Font.ITALIC,36);
		 f2= new Font("Times New Roman",Font.BOLD+Font.ITALIC,18);
		 f3= new Font("Times New Roman",Font.ITALIC,12);
		 f4= new Font("Times New Roman",Font.ITALIC,10);
		 
		 medl=new JLabel("User : "+uname);
         medl.setFont(f2);
         medl.setBounds(50,30,300,30);
         mpanel.add(medl);
		 
		 prl=new JLabel("Phone : "+uphn);
         prl.setFont(f2);
         prl.setBounds(50,70,300,30);
         mpanel.add(prl);
		 
		 amol=new JLabel("Select Amount : ");
         amol.setFont(f2);
         amol.setBounds(50,130,300,30);
         mpanel.add(amol);
		 
		 totlb=new JLabel("Total : "+total);
         totlb.setFont(f2);
         totlb.setBounds(50,200,300,30);
         mpanel.add(totlb);
		 
		 SpinnerNumberModel v1=new SpinnerNumberModel(0,0,1000,1);
		 sp1=new JSpinner(v1);
		 sp1.setBounds(250,130,50,40);
		 sp1.addChangeListener(this);
		 mpanel.add(sp1);
		 
		 
		 table= new JTable();
		 
		 model= new DefaultTableModel();
		 model.setColumnIdentifiers(col);
		 table.setModel(model);
		 table.setFont(f);
		 table.setSelectionBackground(new Color(204,255,255));
		 table.setBackground(new Color(204,204,255));
		 table.setRowHeight(40);
		 
		
		 tablesc=new JScrollPane(table);
	   	 tablesc.setBounds(50,250,550,150);
		 mpanel.add(tablesc);
		 
		 for(int i=0;i<allmed.length;i++){
	         row[0]=allmed[i];
			 row[1]=allmedpri[i];
			 row[2]=allmedam[i];
			 row[3]=allmedtot[i];
			 model.addRow(row);
		}
		 
		 dlt=new JButton("Delete");
		 dlt.setFont(f3);
		 dlt.setBackground( new Color(135,206,250));
		 dlt.setForeground(Color.black);
		 dlt.setBounds(450,80,80,30);
		 dlt.addActionListener(this);
         mpanel.add(dlt);
		 
		 cng=new JButton("Change");
		 cng.setFont(f3);
		 cng.setBackground( new Color(135,206,250));
		 cng.setForeground(Color.black);
		 cng.setBounds(450,140,80,30);
		 cng.addActionListener(this);
         mpanel.add(cng);
		 
		 bac=new JButton("BACK");
		 bac.setFont(f3);
		 bac.setBackground( new Color(135,206,250));
		 bac.setForeground(Color.black);
		 bac.setBounds(450,20,80,30);
		 bac.addActionListener(this);
         mpanel.add(bac);
		 
		 con=new JButton("Confirm");
		 con.setFont(f3);
		 con.setBackground( new Color(135,206,250));
		 con.setForeground(Color.black);
		 con.setBounds(450,200,80,30);
		 con.addActionListener(this);
         mpanel.add(con);
		 
		
		 
		 
		 this.add(mpanel);
		 
	 }
	 public void stateChanged(ChangeEvent e){
		 if(e.getSource()==sp1){
			 itma=sp1.getValue().toString();
			 amol.setText("Change Amount : "+itma);
		 }
	}
	/*public void mouseClicked(MouseEvent e){
		 int selectedrow=table.getSelectedRow();
		 if(selectedrow>=0){
			  String n=model.getValueAt(selectedrow,0).toString();
			  String t=model.getValueAt(selectedrow,2).toString();
			  String a=model.getValueAt(selectedrow,1).toString();
			  medl.setText("Selected Med : "+n);
			  prl.setText("Med Price : "+t);
			  amol.setText("Select Amount : "+a);
			  
		 }
		
	}
	public void mouseReleased(MouseEvent e){}
	public void mouseEntred(MouseEvent e){}
	public void mouseExited(MouseEvent e){}
	public void mousePressed(MouseEvent e){}*/
	
	 public void actionPerformed(ActionEvent e){
		if(e.getSource()==bac){
			 UsLogin usl=new UsLogin();
			 UsRegister usr=new UsRegister();
			 UsHome ushome=new UsHome(uname,uadd,uphn,usl,usr);
			 UsSelection fr=new UsSelection(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,ushome);
			 dispose();
             fr.setVisible(true);
		}
		 else if(e.getSource()==dlt){
			 int selectedrow=table.getSelectedRow();
			 if(selectedrow>=0){
	   	    	 String n=model.getValueAt(selectedrow,0).toString();
			     String t=model.getValueAt(selectedrow,3).toString();
				 String a=model.getValueAt(selectedrow,2).toString();
			
			     int g=  JOptionPane.showConfirmDialog(null,"Delete "+a+" "+n+" from the cart?"," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
			     if(g==JOptionPane.YES_OPTION){
				     model.removeRow(selectedrow);
					 total-=Integer.parseInt(t);
					 totlb.setText("Total : "+total);
					 for(int i=0;i<100;i++){
						 if(allmed[i].equals(n) && allmedam[i].equals(a) ){
							 allmed= removeElement(allmed,i);
							 allmedpri= removeElement(allmedpri,i);
							 allmedam= removeElement(allmedam,i);
							 allmedtot= removeElement(allmedtot,i);
							 break;
						 }
					 }
					 
		         }
			 }
			 else{
				 JOptionPane.showMessageDialog(null,"No row has been selected ");
			 }
			 
		 }
		  else if(e.getSource()==cng){
			 int selectedrow=table.getSelectedRow();
			 int a=Integer.parseInt(itma);
			 String aa= model.getValueAt(selectedrow,2).toString();
			 int aaa=Integer.parseInt(aa);
			 if( selectedrow>=0 ){
			     if(a!=0 && a!=aaa){
				     String dd=model.getValueAt(selectedrow,0).toString();
		             String d=model.getValueAt(selectedrow,1).toString();
					 String k=model.getValueAt(selectedrow,2).toString();
			         String ff=model.getValueAt(selectedrow,3).toString();
			         int g=a*Integer.parseInt(d);
			         String f=Integer.toString(g);
				     int r=  JOptionPane.showConfirmDialog(null,"Change "+dd+" from "+aa+" to "+itma+"?"," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
					 
    			     if(r==JOptionPane.YES_OPTION){
			             model.setValueAt(itma,selectedrow,2);
				         model.setValueAt(f,selectedrow,3);
				         total-=Integer.parseInt(ff);
				         total+=g;
						 totlb.setText("Total : "+total);
						 for(int i=0;i<100;i++){
						     if(allmed[i].equals(dd) && allmedam[i].equals(k) ){
							     
								 allmedam[i]=itma;
							     allmedtot[i]=f;
								 break;
						     }
					     }
			        }
				 }
				 else{
		   		     JOptionPane.showMessageDialog(null,"Invalid Amount ");
				 }
			 }
			 else {
				     JOptionPane.showMessageDialog(null,"No row has been selected ");
			 }
			  
		  }
		  else if(e.getSource()==con){
			  
		      if(total>=500){
			  int g=  JOptionPane.showConfirmDialog(null,"Confirm All Purchase"," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
				 if(g==JOptionPane.YES_OPTION){
					 UsBill fr=new UsBill(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,this);
					 dispose();
					 fr.setVisible(true);
				 }
			  }
		     else{
			 JOptionPane.showMessageDialog(null,"Please purchase for atleast 500 "); 
		    }
	    }
	 }
	 
	 public String[] removeElement(String[]array,int index){
		 String[] newArray=new String[array.length-1];
		 int newArrayIndex=0;
		 for(int i=0;i<array.length;i++){
			 if(i!= index){
				 newArray[newArrayIndex++]=array[i];
			 }
		 }
		 return newArray;
	 }
	 
	 
	
}