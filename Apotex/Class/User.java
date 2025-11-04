package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
public class User extends JFrame{
	
	JPanel mpanel,pan2;
	JLabel bg,upl,logl,regl;
	JTextField usetf;
	JPasswordField passtf;
	JButton log,bac,reg;
	Font f,f1,f2,f3;
	ImageIcon img,logo;
	
	public User(){
		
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
		 f2= new Font("Times New Roman",Font.BOLD+Font.ITALIC,18);
		 f3= new Font("Times New Roman",Font.ITALIC,10);
		 img=new ImageIcon(getClass().getResource("pic4.jpg"));
		 
		 bg=new JLabel(img);
         bg.setBounds(0,0,300,400);
         mpanel.add(bg);
		 
		 pan2=new JPanel();
         pan2.setLayout(null);
		 pan2.setBounds(300,0,630,400);
		 pan2.setBackground(new Color(106,90,205));
		 
		 upl =new JLabel("WELCOME USER");
         upl.setFont(f1);
         upl.setBounds(20,50,250,40);
         pan2.add(upl);
		 
		 logl =new JLabel("Have An Account?");
         logl.setFont(f2);
         logl.setBounds(70,130,150,20);
         pan2.add(logl);
		 
		 log=new JButton("LOGIN");
		 log.setFont(f3);
		 log.setBackground( new Color(65,105,225));
		 log.setForeground(Color.black);
		 log.setBounds(90,160,80,30);
         pan2.add(log);
		 log.addActionListener(new ActionListener(){
		 public void actionPerformed(ActionEvent e){
			 UsLogin fr = new UsLogin();
			 dispose();
			 fr.setVisible(true);
		 }
		 });
		 
		 regl =new JLabel("Create An Account?");
         regl.setFont(f2);
         regl.setBounds(70,210,200,20);
         pan2.add(regl);
		 
		 reg=new JButton("REGISTER");
		 reg.setFont(f3);
		 reg.setBackground( new Color(65,105,225));
		 reg.setForeground(Color.black);
		 reg.setBounds(90,240,80,30);
         pan2.add(reg);
		 reg.addActionListener(new ActionListener(){
		 public void actionPerformed(ActionEvent e){
			 UsRegister fr = new UsRegister();
			 dispose();
			 fr.setVisible(true);
		 }
		 });
		 
		 bac=new JButton("BACK");
		 bac.setFont(f3);
		 bac.setBackground( new Color(65,105,225));
		 bac.setForeground(Color.black);
		 bac.setBounds(205,330,60,30);
         pan2.add(bac);
		 bac.addActionListener(new ActionListener(){
		 public void actionPerformed(ActionEvent e){
			 MainPanel fr = new MainPanel();
			 dispose();
			 fr.setVisible(true);
		 }
		 });
		 
		 mpanel.add(pan2);
		 this.add(mpanel);
		 
	}
	
	
	
	public static void main(String []args){
		User frame=new User();
		frame.setVisible(true);
		
    }
}