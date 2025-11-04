package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
public class AdLogin extends JFrame implements ActionListener{
	JPanel mpanel,pan2;
	JLabel bg,upl,use,pass,adc;
	JTextField usetf,adctf;
	JPasswordField passtf;
	JButton log,bac;
	Font f,f1,f2,f3;
	ImageIcon img,logo;
	String aname,apass,acode,aphn;
	String AMedName[]=new String[]{"Napa","Brufen","Aspirin","Cetrizine","Loratadine","Vitamin D3","Metformin","Glimpiride","Amlodipine","Losartan","Atorvastatin","Omeprazole","Ranitidine","Azithromycin","Amoxicillin","Cefixime","Ciprofloxacin","Levofloxacin","Montelukast","Salbutamol"};
    String AMedPrice[]=new String[]{"5","15","5","10","15","20","5","5","5","5","10","5","5","40","10","10","15","30","15","10"};
	String BMedName[]=new String[]{"Paracetamol","Ibuprofen","Cetrizine","Loratadine","Zinc","Multivitamin","Amoxicillin","Cefixime","Ofloxacin","Chloramphenicol","Mucosol","Adovas","Ofcof","Cough","Entacid"};
    String BMedPrice[]=new String[]{"40","50","60","50","60","70","100","80","120","50","30","40","60","80","180"};
	String CMedName[]=new String[]{"Benovate","Daktarin","Lamisil","Clotrimazole","Hydrocortisone","Flusidic Acid","Elocon","Neosporin","Polymyxin B","Eczin","Dermovate","Lucasol"};
    String CMedPrice[]=new String[]{"150","100","150","100","130","120","200","250","180","300","300","120"};
	String DMedName[]=new String[] {"Band aid","Hexisol","Detol","Savlon","Whisper ultra","Stayfree","Kotex","Microgynon","Ovral-L","Yasmin","Vicks","Inhelaer","Moov","Eno","Civit","Haz mula "};
    String DMedPrice[]=new String[]{"5","60","80","80","300","180","200","100","150","700","90","130","95","15","2","1"};
	
	public AdLogin(){
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(0,0,630,420);
		this.setTitle("Apotex");
		this.setLocationRelativeTo(null);
		logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 
		 f= new Font("Times New Roman",Font.ITALIC,16);
		 f1= new Font("Times New Roman",Font.BOLD+Font.ITALIC,28);
		 f2= new Font("Times New Roman",Font.BOLD+Font.ITALIC,14);
		 f3= new Font("Times New Roman",Font.ITALIC,12);
		 img=new ImageIcon(getClass().getResource("pic2.png"));
		 
		 bg=new JLabel(img);
         bg.setBounds(0,0,300,400);
         mpanel.add(bg);
		 
		 pan2=new JPanel();
         pan2.setLayout(null);
		 pan2.setBounds(300,00,630,400);
		 pan2.setBackground(new Color(65,105,225));
		 
		 upl =new JLabel("WELCOME ADMIN");
         upl.setFont(f1);
         upl.setBounds(20,50,250,40);
         pan2.add(upl);
		 
		 use =new JLabel("USER NAME");
         use.setFont(f2);
         use.setBounds(50,110,150,20);
         pan2.add(use);
		 
		 usetf =new JTextField();
         usetf.setBounds(50,140,150,25);
		 usetf.setBackground(new Color(100,149,237));
         pan2.add(usetf);
		 
		 pass =new JLabel("PASSWORD");
         pass.setFont(f2);
         pass.setBounds(50,175,150,20);
         pan2.add(pass);
		 
		 passtf =new JPasswordField();
         passtf.setBounds(50,200,150,25);
		 passtf.setBackground(new Color(100,149,237));
         pan2.add(passtf);
		 
		 adc =new JLabel("ADMIN CODE");
         adc.setFont(f2);
         adc.setBounds(50,235,250,20);
         pan2.add(adc);
		 
		 adctf =new JTextField();
         adctf.setBounds(50,260,150,25);
		 adctf.setBackground(new Color(100,149,237));
         pan2.add(adctf);
		 
		 log=new JButton("LOGIN");
		 log.setFont(f3);
		 log.setBackground( new Color(25,25,112));
		 log.setForeground(Color.black);
		 log.setBounds(55,330,80,30);
         pan2.add(log);
		 log.addActionListener(this);
		 
		 
		 bac=new JButton("BACK");
		 bac.setFont(f3);
		 bac.setBackground( new Color(25,25,112));
		 bac.setForeground(Color.black);
		 bac.setBounds(200,330,80,30);
         pan2.add(bac);
		 bac.addActionListener(this);
		 
		 
		mpanel.add(pan2);
		this.add(mpanel);
	}
	 public void actionPerformed(ActionEvent e){
		if(e.getSource()==log){
			
			aname=usetf.getText().toString();
			 acode= adctf.getText().toString();
			 apass= passtf.getText().toString();
			 if(aname.equals("")||apass.equals("")||acode.equals("")){
				 
				 JOptionPane.showMessageDialog(null," Enter All Info");
			 }
			 else{
				 try{
				 
			         int code=Integer.parseInt(acode);
					 
					 if(aname.equals("Ishrar")&&apass.equals("123")){
				         aphn="01622730765";
					     dispose();
					     AdHome fr = new AdHome(aname,aphn,acode,AMedName,AMedPrice,BMedName,BMedPrice,CMedName,CMedPrice,DMedName,DMedPrice,this);
					     fr.setVisible(true);
				     }
				     else if(aname.equals("Siam")&&apass.equals("123")){
				         aphn="01873086894";
					     dispose();
					     AdHome fr = new AdHome(aname,aphn,acode,AMedName,AMedPrice,BMedName,BMedPrice,CMedName,CMedPrice,DMedName,DMedPrice,this);
					     fr.setVisible(true);
				     }
					 else if(aname.equals("Monsur")&&apass.equals("123")){
				         aphn="01880584964";
					     dispose();
					     AdHome fr = new AdHome(aname,aphn,acode,AMedName,AMedPrice,BMedName,BMedPrice,CMedName,CMedPrice,DMedName,DMedPrice,this);
					     fr.setVisible(true);
				     }
					 else if(aname.equals("Priyoti")&&apass.equals("123")){
				         aphn="01726764558";
					     dispose();
					     AdHome fr = new AdHome(aname,aphn,acode,AMedName,AMedPrice,BMedName,BMedPrice,CMedName,CMedPrice,DMedName,DMedPrice,this);
					     fr.setVisible(true);
				     }
					 else if(aname.equals("Sawon")&&apass.equals("123")){
				         aphn="01992433045";
					     dispose();
					     AdHome fr = new AdHome(aname,aphn,acode,AMedName,AMedPrice,BMedName,BMedPrice,CMedName,CMedPrice,DMedName,DMedPrice,this);
					     fr.setVisible(true);
				     }
					 else if(aname.equals("admin")&&apass.equals("123")){
				         aphn="01626267247";
					     dispose();
					     AdHome fr = new AdHome(aname,aphn,acode,AMedName,AMedPrice,BMedName,BMedPrice,CMedName,CMedPrice,DMedName,DMedPrice,this);
					     fr.setVisible(true);
				     }
					 else{
						 JOptionPane.showMessageDialog(null,"Invalid Pass");
					     usetf.setText("");
					     passtf.setText("");
					     adctf.setText("");
					 }
				
				 }
				 catch(NumberFormatException ex){
					 
					 JOptionPane.showMessageDialog(null,"Invalid Code");
					 usetf.setText("");
					 passtf.setText("");
					 adctf.setText("");
				 
			     }
			 }
		}
		else if(e.getSource()==bac){
			MainPanel fr = new MainPanel();
			 dispose();
			 fr.setVisible(true);
		}
	}
	
	
	public static void main(String []args){
		AdLogin frame=new AdLogin();
		frame.setVisible(true);
		
    }
	
}