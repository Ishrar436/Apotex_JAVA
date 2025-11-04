package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import java.util.*;
public class UsMedBuy extends JFrame implements ActionListener,ChangeListener{
	JPanel mpanel,p1;
	JLabel bg,upl,upl2,medl,prl,amol,medl2,prl2,amol2;
	JButton ad,bac,cart;
	JComboBox med;
	JSpinner sp1;
	Font f,f1,f2,f3,f4;
	ImageIcon logo;
	String MedName[]=new String[]{"Napa","Brufen","Aspirin","Cetrizine","Loratadine","Vitamin D3","Metformin","Glimpiride","Amlodipine","Losartan","Atorvastatin","Omeprazole","Ranitidine","Azithromycin","Amoxicillin","Cefixime","Ciprofloxacin","Levofloxacin","Montelukast","Salbutamol"};
    String MedPrice[]=new String[]{"5","15","5","10","15","20","5","5","5","5","10","5","5","40","10","10","15","30","15","10"};
	String uname,uadd,uphn,upass; 
	 String allmed[];
	 String allmedam[];
	 String allmedpri[];
	 String allmedtot[];
	 int total;
	 UsHome ushome;
	 UsSelection uss;
	 
	 String itmn,itmp,itma,itmt;
	 
	
	public UsMedBuy(String uname,String uadd,String uphn,String allmed[],String allmedam[],String allmedpri[],String allmedtot[],int total,UsSelection uss){
		
		this.uname=uname;
		this.uadd=uadd;
		this.uphn=uphn;
		this.allmed=allmed;
		this.allmedam=allmedam;
		this.allmedpri=allmedpri;
		this.allmedtot=allmedtot;
		this.total=total;
		this.uss=uss;
		
		
		
		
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
		 
		 
		 bg=new JLabel();
         bg.setBounds(0,0,630,420);
         mpanel.add(bg);
		 
		 p1=new JPanel();
         p1.setLayout(null);
		 p1.setBackground(new Color(0,0,0,0));
		 p1.setBounds(0,0,580,400);
		 
		 upl2=new JLabel("Available Item");
         upl2.setFont(f);
         upl2.setBounds(20,160,400,30);
         p1.add(upl2);
		 
		 med=new JComboBox(MedName);
	     med.setBounds(20,200,150,40);
	     med.setEditable(true);
		 med.addActionListener(this);
		 p1.add(med);
		 
		 upl=new JLabel("Medicine Section");
         upl.setFont(f1);
         upl.setBounds(170,30,450,50);
         p1.add(upl);
		 
		 medl=new JLabel("Selected Item : ");
         medl.setFont(f2);
         medl.setBounds(200,150,300,30);
         p1.add(medl);
		 
		 prl=new JLabel("Item Price : ");
         prl.setFont(f2);
         prl.setBounds(200,200,300,30);
		 p1.add(prl);
		 
		  amol=new JLabel("Select Amount : ");
         amol.setFont(f2);
         amol.setBounds(200,250,300,30);
		 amol.setBackground(new Color(0,0,0,0));
         p1.add(amol);
		 
		
		  medl2=new JLabel();
         medl2.setFont(f2);
         medl2.setBounds(350,150,300,30);
         mpanel.add(medl2);
		 
		 prl2=new JLabel();
         prl2.setFont(f2);
         prl2.setBounds(350,200,300,30);
         mpanel.add(prl2);
		 
		 amol2=new JLabel();
         amol2.setFont(f2);
         amol2.setBounds(350,250,300,30);
         mpanel.add(amol2);
		 
		 SpinnerNumberModel v1=new SpinnerNumberModel(0,0,1000,1);
		 sp1=new JSpinner(v1);
		 sp1.setBounds(450,250,50,40);
		 sp1.addChangeListener(this);
		 p1.add(sp1);
		 
		 ad=new JButton("ADD");
		 ad.setFont(f3);
		 ad.setBackground( new Color(135,206,250));
		 ad.setForeground(Color.black);
		 ad.setBounds(400,320,70,30);
		 ad.addActionListener(this);
         p1.add(ad);
		 
		 bac=new JButton("BACK");
		 bac.setFont(f3);
		 bac.setBackground( new Color(135,206,250));
		 bac.setForeground(Color.black);
		 bac.setBounds(100,320,70,30);
		 bac.addActionListener(this);
         p1.add(bac);
		 
		 cart=new JButton("CART");
		 cart.setFont(f3);
		 cart.setBackground( new Color(135,206,250));
		 cart.setForeground(Color.black);
		 cart.setBounds(250,320,70,30);
		 cart.addActionListener(this);
         p1.add(cart);
		 
		 
		 bg.add(p1);
		 this.add(mpanel);
	}
	public void stateChanged(ChangeEvent e){
		 if(e.getSource()==sp1){
			 
			 itma=sp1.getValue().toString();
			 amol2.setText(itma);
			 
		 }
	}
	
	public void actionPerformed(ActionEvent e){
		 if(e.getSource()==bac){
			 UsLogin usl=new UsLogin();
			 UsRegister usr=new UsRegister();
			 UsHome ushome=new UsHome(uname,uadd,uphn,usl,usr);
			 UsSelection fr=new UsSelection(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,ushome);
			 dispose();
             fr.setVisible(true);			 
		 }
		 else if(e.getSource()== med){
			 itmn= med.getSelectedItem().toString();
		     for(int i=0;i<=MedName.length;i++){
			     if(MedName[i].equals(itmn)){
				    
				     itmp=MedPrice[i];
					 medl2.setText(itmn);
					 prl2.setText(itmp);
				 }
			 }
			 
		 }
		 else if(e.getSource()==ad){
			 int a=Integer.parseInt(itma);
			 int x=a*Integer.parseInt(itmp);
			 String itmt=Integer.toString(x);
			 if(a!=0){
			     int r=  JOptionPane.showConfirmDialog(null,"Add "+itma+" "+itmn+" to cart ?" ," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
			     if(r==JOptionPane.YES_OPTION){
				     for(int i=0;i<=100;i++){
						 if(allmed[i]==null){
							 allmed[i]=itmn;
							 allmedam[i]=itma;
							 allmedpri[i]=itmp;
							 allmedtot[i]=itmt;
							 total+=x;
							 break;
						 }
						 System.out.println(allmed[i]+"\n");
					 }
			         
			     } 
			 }
			 else{
				 JOptionPane.showMessageDialog(null,"Invalid Amount");
				 
			 }
			 
		 }
		 else if(e.getSource()==cart){
			 UsSyrupBuy ussy=new UsSyrupBuy(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,uss);
			 UsCreamBuy uscc=new UsCreamBuy(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,uss);
			 UsOtherBuy uso=new UsOtherBuy(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,uss);
			 Ucart fr=new Ucart(uname,uadd,uphn,allmed,allmedam,allmedpri,allmedtot,total,this,ussy,uscc,uso);
			 dispose();
			 fr.setVisible(true);
		 }
	}
     
	
	
	
	
}