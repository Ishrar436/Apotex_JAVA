package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
public class UsLogin extends JFrame implements ActionListener{
	JPanel mpanel,pan2;
	JLabel bg,upl,use,pass;
	JTextField usetf;
	JPasswordField passtf;
	JButton log,bac;
	Font f,f1,f2,f3;
	ImageIcon img,logo;
	String uname,upass,uadd,uphn;
	
	public UsLogin(){
		
		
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
		 img=new ImageIcon(getClass().getResource("pic3.png"));
		 
		 
		 bg=new JLabel(img);
         bg.setBounds(0,0,300,400);
         mpanel.add(bg);
		 
		 pan2=new JPanel();
         pan2.setLayout(null);
		 pan2.setBounds(300,00,630,400);
		 pan2.setBackground(new Color(0,191,255));
		 
		 upl =new JLabel("WELCOME USER");
         upl.setFont(f1);
         upl.setBounds(20,50,250,40);
         pan2.add(upl);
		 
		 use =new JLabel("USER NAME");
         use.setFont(f2);
         use.setBounds(50,130,150,20);
         pan2.add(use);
		 
		 usetf =new JTextField();
         usetf.setBounds(50,160,150,25);
		 usetf.setBackground(new Color(135,206,250));
         pan2.add(usetf);
		 
		 pass =new JLabel("PASSWORD");
         pass.setFont(f2);
         pass.setBounds(50,200,150,20);
         pan2.add(pass);
		 
		 passtf =new JPasswordField();
         passtf.setBounds(50,230,150,25);
		 passtf.setBackground(new Color(135,206,250));
         pan2.add(passtf);
		 

		 
		 log=new JButton("LOGIN");
		 log.setFont(f3);
		 log.setBackground( new Color(70,130,180));
		 log.setForeground(Color.black);
		 log.setBounds(55,280,80,30);
         pan2.add(log);
		 log.addActionListener(this);
		 
		 bac=new JButton("BACK");
		 bac.setFont(f3);
		 bac.setBackground( new Color(70,130,180));
		 bac.setForeground(Color.black);
		 bac.setBounds(180,280,80,30);
         pan2.add(bac);
		 bac.addActionListener(this);
		 
		 
		mpanel.add(pan2);
		this.add(mpanel);
	}
	
	public void actionPerformed(ActionEvent ae){
		
		if(ae.getSource()==bac){
			 User fr = new User();
			 dispose();
			 fr.setVisible(true);
		}
		else if(ae.getSource()==log){
			uname=usetf.getText().toString();
			     upass=passtf.getText().toString();
			    if(uname.equals("Ishrar")&&upass.equals("123")){
					uadd="136/154,Mirpur,Dhaka";
					uphn="01622730765";
					dispose();
					UsRegister usr=new UsRegister();
					UsHome fr = new UsHome(uname,uadd,uphn,this,usr);
					fr.setVisible(true);
					
					
			    }
				else if(uname.equals("Siam")&&upass.equals("123")){
					uadd="3-A Uttara,Dhaka";
					uphn="01873086894";
					dispose();
					UsRegister usr=new UsRegister();
					UsHome fr = new UsHome(uname,uadd,uphn,this,usr );
					fr.setVisible(true);
					
			    }
				else if(uname.equals("Monsur")&&upass.equals("123")){
					uadd="2-E,Uttara,Dhaka";
					uphn="01880584964";
					dispose();
					UsRegister usr=new UsRegister();
					UsHome fr = new UsHome(uname,uadd,uphn,this,usr );
					fr.setVisible(true);
			    }
				else if(uname.equals("Priyoti")&&upass.equals("123")){
					uadd="Section-6,Mirpur,Dhaka";
					uphn="01726764558";
					dispose();
					UsRegister usr=new UsRegister();
					UsHome fr = new UsHome(uname,uadd,uphn,this,usr );
					fr.setVisible(true);
			    }
				else if(uname.equals("Sawon")&&upass.equals("123")){
					uadd="Mugda,Dhaka";
					uphn="01811323065";
					dispose();
					UsRegister usr=new UsRegister();
					UsHome fr = new UsHome(uname,uadd,uphn,this,usr );
					fr.setVisible(true);
			    }
				else if(uname.equals("user")&&upass.equals("123")){
					uadd="Kuril,Dhaka";
					uphn="019384837383";
					dispose();
					UsRegister usr=new UsRegister();
					UsHome fr = new UsHome(uname,uadd,uphn,this,usr );
					fr.setVisible(true);
			    }
				else if(uname.equals("")|| upass.equals("")){
				    JOptionPane.showMessageDialog(null," Enter username and password");
				
			     }
				 else{
				    JOptionPane.showMessageDialog(null," Invalid Username or Password");
					passtf.setText("");
					usetf.setText("");
			    }
		}
		
	}


	
	
	public static void main(String []args){
		UsLogin frame=new UsLogin();
		frame.setVisible(true);
		
    }
	
}