package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import java.io.*;
import javax.swing.DefaultComboBoxModel;
public class AdMedPanel extends JFrame implements ActionListener{
	JPanel mpanel;
	JComboBox<String> med;
	JLabel medl,prl,nprl,anml,nmedl,nprl2,ul ;
	JTextField nmedtf,npritf2,npritf;
	JButton ad,cng,bac,dlt,con;
	Font f,f1,f2,f3,f4;
	ImageIcon logo;
	DefaultComboBoxModel mdl;
	 String aname,acode,aphn;
	 String itmn,itmp;
	 int index;
	 String AMedName[];
	 String AMedPrice[];
	 String BMedName[];
	 String BMedPrice[];
	 String CMedName[];
	 String CMedPrice[];
	 String DMedName[];
	 String DMedPrice[];
	 AdSelection ads;
	 public AdMedPanel(String aname,String aphn,String acode,String AMedName[],String AMedPrice[],String BMedName[],String BMedPrice[],String CMedName[],String CMedPrice[],String DMedName[],String DMedPrice[],AdSelection ads){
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
		this.ads=ads;
		
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(0,0,650,450);
		this.setTitle("Apotex");
		this.setLocationRelativeTo(null);
		logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 mpanel.setBackground(Color.white);
		 mpanel.setBackground(new Color(0,153,153));
		 
		 f= new Font("Times New Roman",Font.ITALIC,20);
		 f1= new Font("Times New Roman",Font.BOLD+Font.ITALIC,36);
		 f2= new Font("Times New Roman",Font.BOLD+Font.ITALIC,14);
		 f3= new Font("Times New Roman",Font.ITALIC,12);
		 f4= new Font("Times New Roman",Font.ITALIC,10);
		  
	     mdl=new DefaultComboBoxModel(AMedName);
		med=new JComboBox();
	     med.setBounds(20,100,150,40);
	     med.setEditable(true);
		 med.setModel(mdl);
		 med.addActionListener(this);
		 mpanel.add(med); 
		 
		 ul=new JLabel("Medicine Section ");
         ul.setFont(f);
         ul.setBounds(250,10,300,30);
         mpanel.add(ul);
		 
		  medl=new JLabel("Selected Item : ");
         medl.setFont(f2);
         medl.setBounds(200,50,300,30);
         mpanel.add(medl);
		 
		 prl=new JLabel("Item Price : ");
         prl.setFont(f2);
         prl.setBounds(200,100,300,30);
		 mpanel.add(prl);
		 
		 nprl=new JLabel("New Price For item  : ");
         nprl.setFont(f2);
         nprl.setBounds(200,150,300,30);
		 mpanel.add(nprl);
		 
		  cng=new JButton("Change");
		 cng.setFont(f3);
		 cng.setBackground( new Color(0,204,204));
		 cng.setForeground(Color.black);
		 cng.setBounds(450,120,80,30);
		 cng.addActionListener(this);
         mpanel.add(cng);
		 
		 dlt=new JButton("Delete");
		 dlt.setFont(f3);
		 dlt.setBackground( new Color(0,204,204));
		 dlt.setForeground(Color.black);
		 dlt.setBounds(450,70,80,30);
		 dlt.addActionListener(this);
         mpanel.add(dlt);
		 
		 npritf =new JTextField();
         npritf.setBounds(350,150,40,25);
		 npritf.setBackground(new Color(0,255,255));
         mpanel.add(npritf);
		 
		 anml=new JLabel("Add New Item   ");
         anml.setFont(f);
         anml.setBounds(250,220,300,30);
		 mpanel.add(anml);
		 
		 nmedl=new JLabel("Item Name  : ");
         nmedl.setFont(f2);
         nmedl.setBounds(50,280,150,30);
		 mpanel.add(nmedl);
		 
		 nmedtf =new JTextField();
         nmedtf.setBounds(170,280,80,25);
		 nmedtf.setBackground(new Color(0,255,255));
         mpanel.add(nmedtf);
		 
		 nprl2=new JLabel("Item Price  : ");
         nprl2.setFont(f2);
         nprl2.setBounds(300,280,150,30);
		 mpanel.add(nprl2);
		 
		 npritf2 =new JTextField();
         npritf2.setBounds(380,280,40,25);
		 npritf2.setBackground(new Color(0,255,255));
         mpanel.add(npritf2);
		 
		 ad=new JButton("ADD");
		 ad.setFont(f3);
		 ad.setBackground( new Color(0,204,204));
		 ad.setForeground(Color.black);
		 ad.setBounds(450,280,80,30);
		 ad.addActionListener(this);
         mpanel.add(ad);
		 
		 bac=new JButton("Back");
		 bac.setFont(f3);
		 bac.setBackground( new Color(0,204,204));
		 bac.setForeground(Color.black);
		 bac.setBounds(375,350,80,30);
		 bac.addActionListener(this);
         mpanel.add(bac);
		 
		 con=new JButton("SAVE");
		 con.setFont(f3);
		 con.setBackground( new Color(0,204,204));
		 con.setForeground(Color.black);
		 con.setBounds(175,350,80,30);
		 con.addActionListener(this);
         mpanel.add(con);
		 
	 
	 
	     
		 
		 this.add(mpanel);
	 }
	 
	 public void actionPerformed(ActionEvent e){
		 if(e.getSource()==cng){
			 if(itmn.equals("")){
				 JOptionPane.showMessageDialog(null,"SelectItem");
			 }
			 else{
			 
			 String np=npritf.getText().toString();
			 if(np.equals("")){
				  JOptionPane.showMessageDialog(null,"Enter Input");
			 }
				 
			 else{
					 try{
						 int x=Integer.parseInt(np);
						 if(x>0 && !np.equals(itmp)){
							 int r=  JOptionPane.showConfirmDialog(null,itmn+" price from "+itmp+" to "+np ," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
			                if(r==JOptionPane.YES_OPTION){
					         for(int i=0;i<=AMedName.length;i++){
			                     if(AMedName[i].equals(itmn)){
							         AMedPrice[i]=np;
							         prl.setText("Item Price : "+np);
									 npritf.setText("");
									 itmp=np;
						          }
							 }
						 }
					    else if(r==JOptionPane.NO_OPTION){
					                  npritf.setText("");
								 
					    }
						}
						else{
							JOptionPane.showMessageDialog(null,"Invalid Price");
							npritf.setText("");
						}
				         
						
					 }catch(NumberFormatException ex){
				         JOptionPane.showMessageDialog(null,"Invalid Input");
				         npritf.setText("");
			        }
			}
			}
			 
				 
			 
			 
			 
		 }
		 else if(e.getSource()== dlt){
			 if(index>-1){
			 int r=  JOptionPane.showConfirmDialog(null,"Delete "+itmn+" ?"," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
			     if(r==JOptionPane.YES_OPTION){
					 
					 for(int i=0;i<100;i++){
						 if(AMedName[i].equals(itmn) && AMedPrice[i].equals(itmp) ){
							 AMedName= removeElement(AMedName,i);
							 AMedPrice= removeElement(AMedPrice,i);
							 medl.setText("Selected Item : ");
					         prl.setText("Item Price : ");
							 med.removeItem(itmn);
							 break;
						 }
					 }
				 }
			 }
			 else{
				 JOptionPane.showMessageDialog(null,"Select Item");
			 }
		 }
		  else if(e.getSource()== ad){
	
				 String nm= nmedtf.getText().toString();
				 String np= npritf2.getText().toString();
				 if(nm.equals("")||np.equals("")){
					 JOptionPane.showMessageDialog(null,"Enter Input");
				 }
				else {	 
					 
					 
					 try{
						 int x= Integer.parseInt(np);
						 if(x>0){
				         int r=  JOptionPane.showConfirmDialog(null,"Add "+nm+" To list ?" ," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
			             if(r==JOptionPane.YES_OPTION){
					          AMedName=Arrays.copyOf(AMedName,AMedName.length+1);
					          AMedPrice=Arrays.copyOf(AMedPrice,AMedPrice.length+1);
					          AMedName[AMedName.length-1]=nm;
					          AMedPrice[AMedPrice.length-1]=np;
					         med.addItem(nm);
							 nmedtf.setText("");
							 npritf2.setText("");
						 }
						 else {
					         nmedtf.setText("");
				             npritf2.setText("");
					    }
						}
						else{
							JOptionPane.showMessageDialog(null,"Invalid Price");
				           nmedtf.setText("");
				           npritf2.setText("");
						}
						
					 }catch(NumberFormatException ex){
				           JOptionPane.showMessageDialog(null,"Invalid Input");
				           nmedtf.setText("");
				           npritf2.setText("");
			         }
						 
				 }
				
			 }
		 
		 
		 else if(e.getSource()== med){
			 itmn= med.getSelectedItem().toString();
             index=med.getSelectedIndex();
			 for(int i=0;i<=AMedName.length;i++){
			     if(AMedName[i].equals(itmn)){
				    
				     itmp=AMedPrice[i];
					 medl.setText("Selected Item : "+AMedName[i]);
					 prl.setText("Item Price : "+AMedPrice[i]);
					 
				 }
			 }
			 
		 }
		 else if(e.getSource()== bac){
			 AdLogin ad =new AdLogin(); 
			 AdHome adh = new AdHome(aname,aphn,acode,AMedName,AMedPrice,BMedName,BMedPrice,CMedName,CMedPrice,DMedName,DMedPrice,ad);
			 AdSelection fr = new AdSelection(aname,aphn,acode,AMedName,AMedPrice,BMedName,BMedPrice,CMedName,CMedPrice,DMedName,DMedPrice,adh);
			 dispose();
	         fr.setVisible(true);
		 }
		 else if(e.getSource()==con){
			  int r=  JOptionPane.showConfirmDialog(null,"Save All Changes" ," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
			   if(r==JOptionPane.YES_OPTION){
				   try{
				 
				 FileWriter myWriter = new FileWriter("C:\\Users\\Ishrar Islam\\Desktop\\JAVA\\Final Project\\Apotex\\Admin List\\AdMedicineList.txt");
				 myWriter.write("Admin Name : "+aname+"\n");
				 myWriter.write("Admin Code : "+acode+"\n");
				 myWriter.write("\nSection : Medicine\n");
				 myWriter.write("New Item and Price  \n"+"\n");
				 
				 for(int i=0;i<AMedName.length;i++){
					 myWriter.write("Name: "+AMedName[i]+"          Price: "+AMedPrice[i]+"\n");
				 }
				 
				 myWriter.close();
				 
			 }catch (IOException ex) {
				  JOptionPane.showMessageDialog(null,"Invalid Input");
			 }
			 
			 JOptionPane.showMessageDialog(null,"Changed Data saved to File");
			   AdLogin ad=new AdLogin();
			   AdHome fr= new AdHome(aname,aphn,acode,AMedName,AMedPrice,BMedName,BMedPrice,CMedName,CMedPrice,DMedName,DMedPrice,ad);
			   dispose();
			   fr.setVisible(true);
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