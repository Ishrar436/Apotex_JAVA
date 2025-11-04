package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
public class UsRegister extends JFrame implements ActionListener{
	
	JPanel mpanel,pan2;
	JLabel bg,use,pass,phn,adr,usla;
	JTextField usetf,phntf,adrtf;
	JPasswordField passtf;
	JButton log,bac,reg;
	Font f,f1,f2,f3;
	ImageIcon img,logo;
	String uname,uadd,uphn,upass;
	
	
	 public UsRegister(){
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(0,0,630,420);
		this.setTitle("Apotex");
		this.setLocationRelativeTo(null);
		logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		
		 
		 
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 mpanel.setBackground(new Color(30,144,255));
		 
		 f= new Font("Times New Roman",Font.ITALIC,16);
		 f1= new Font("Times New Roman",Font.BOLD+Font.ITALIC,26);
		 f2= new Font("Times New Roman",Font.BOLD+Font.ITALIC,14);
		 f3= new Font("Times New Roman",Font.ITALIC,10);
		 img=new ImageIcon(getClass().getResource("pic5.png"));
		 
		 bg=new JLabel(img);
         bg.setBounds(0,0,300,400);
         mpanel.add(bg);
		 
		 pan2=new JPanel();
         pan2.setLayout(null);
		 pan2.setBounds(300,0,630,400);
		 pan2.setBackground(new Color(30,144,255));
		 
		 
		 usla =new JLabel("USER REGISTER ");
         usla.setFont(f1);
         usla.setBounds(50,15,250,30);
         pan2.add(usla);

		 
		 use =new JLabel("USER NAME");
         use.setFont(f2);
         use.setBounds(50,65,150,20);
         pan2.add(use);
		 
		 usetf =new JTextField();
         usetf.setBounds(50,90,150,25);
		 usetf.setBackground(new Color(135,206,235));
         pan2.add(usetf);
		 
		 pass =new JLabel("PASSWORD");
         pass.setFont(f2);
         pass.setBounds(50,125,150,20);
         pan2.add(pass);
		 
		 passtf =new JPasswordField();
         passtf.setBounds(50,150,150,25);
		 passtf.setBackground(new Color(135,206,235));
         pan2.add(passtf);
		 
		 phn =new JLabel("PHONE NO");
         phn.setFont(f2);
         phn.setBounds(50,185,250,20);
         pan2.add(phn);
		 
		 phntf =new JTextField();
         phntf.setBounds(50,210,150,25);
		 phntf.setBackground(new Color(135,206,235));
         pan2.add(phntf);
		 
		 adr =new JLabel("ADDRESS");
         adr.setFont(f2);
         adr.setBounds(50,240,250,20);
         pan2.add(adr);
		 
		 adrtf =new JTextField();
         adrtf.setBounds(50,270,150,25);
		 adrtf.setBackground(new Color(135,206,235));
         pan2.add(adrtf);
		 
		 log=new JButton("REGISTER");
		 log.setFont(f3);
		 log.setBackground( new Color(70,130,180));
		 log.setForeground(Color.black);
		 log.setBounds(55,330,80,30);
         pan2.add(log);
		 log.addActionListener(this);
		 
		 bac=new JButton("BACK");
		 bac.setFont(f3);
		 bac.setBackground( new Color(70,130,180));
		 bac.setForeground(Color.black);
		 bac.setBounds(200,330,80,30);
         pan2.add(bac);
		 bac.addActionListener(this);
		 
		 
		mpanel.add(pan2);
		this.add(mpanel);
		
	}
	public void actionPerformed(ActionEvent ae){
		if(ae.getSource()==log){
			 uname=usetf.getText().toString();
			 uphn= phntf.getText().toString();
			 uadd= adrtf.getText().toString();
			 upass= passtf.getText().toString();
			 
			 if(uname.equals("")||upass.equals("")||uphn.equals("")||uadd.equals("")){
				 
				 JOptionPane.showMessageDialog(null," Enter All Info");
			 }
			 else{
				 try{
				 
			     long phone=Long.parseLong(uphn);
				 dispose();
				 UsLogin usl=new UsLogin();
				 UsHome fr = new UsHome(uname,uadd,uphn,usl,this);
			     fr.setVisible(true);
				 
				 
			     }catch(NumberFormatException ex){
					 
					 JOptionPane.showMessageDialog(null,"Invalid Input");
					 phntf.setText("");
				 
			     }
				 
			 }
		}
		else if(ae.getSource()==bac){
			User fr = new User();
			 dispose();
			 fr.setVisible(true);
		}
	}
	
	
	public static void main(String []args){
		UsRegister frame=new UsRegister();
		frame.setVisible(true);
		
    }
}