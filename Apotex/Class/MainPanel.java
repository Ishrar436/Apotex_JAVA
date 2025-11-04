package Class;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.lang.*;
import java.awt.event.*;
public class MainPanel extends JFrame{
	
	JPanel mpanel,pan2;
	JLabel bg,upl1,upl2,log1,log2;
	ImageIcon img,logo;
	JButton adm,use,exi;
	Font f,f1,f2,f3;
	public MainPanel(){
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(0,0,630,420);
		this.setTitle("Apotex");
		this.setLocationRelativeTo(null);
		logo=new ImageIcon(getClass().getResource("Logo.jpg"));
		this.setIconImage(logo.getImage());
		 
		 mpanel=new JPanel();
         mpanel.setLayout(null);
		 
		 f= new Font("Times New Roman",Font.ITALIC,16);
		 f1= new Font("Times New Roman",Font.BOLD+Font.ITALIC,32);
		 f2= new Font("Times New Roman",Font.BOLD+Font.ITALIC,22);
		 f3= new Font("Times New Roman",Font.ITALIC,10);
		 img=new ImageIcon(getClass().getResource("pic1.jpg"));
		 
		 bg=new JLabel(img);
         bg.setBounds(0,0,630,420);
         mpanel.add(bg);
		 
		 pan2=new JPanel();
         pan2.setLayout(null);
		 pan2.setBounds(100,20,530,370);
		 pan2.setBackground(new Color(0,0,0,0));
		 
		 upl1 =new JLabel(" APOTEX ");
         upl1.setFont(f1);
         upl1.setBounds(250,50,210,40);
         pan2.add(upl1);
		 
		 upl2 =new JLabel(" Your friendly drugstore ");
         upl2.setFont(f);
         upl2.setBounds(320,80,210,30);
         pan2.add(upl2);
		 
		 log1=new JLabel("Login As ,");
         log1.setFont(f2);
         log1.setBounds(160,200,200,30);
         pan2.add(log1);
		 
		 log2=new JLabel("Login As ,");
         log2.setFont(f2);
         log2.setBounds(350,200,200,30);
         pan2.add(log2);
		 
		 adm=new JButton("ADMIN");
		 adm.setFont(f);
		 adm.setBackground(new Color(102,205,170));
		 adm.setForeground(Color.black);
		 adm.setBounds(160,260,100,50);
         pan2.add(adm);
		 adm.addActionListener(new ActionListener(){
		 public void actionPerformed(ActionEvent e){
			 AdLogin fr = new AdLogin();
			 dispose();
			 fr.setVisible(true);
		 }
		 });
		 
		 use=new JButton("USER");
		 use.setFont(f);
		 use.setBackground( new Color(102,205,170));
		 use.setForeground(Color.black);
		 use.setBounds(350,260,100,50);
         pan2.add(use);
		 use.addActionListener(new ActionListener(){
		 public void actionPerformed(ActionEvent e){
			 User fr = new User();
			 dispose();
			 fr.setVisible(true);
		 }
		 });
		 
		 exi=new JButton("Exit");
		 exi.setFont(f3);
		 exi.setBackground(new Color(255,127,80));
		 exi.setForeground(Color.black);
		 exi.setBounds(460,25,50,20);
         pan2.add(exi);
		 exi.addActionListener(new ActionListener(){
		 public void actionPerformed(ActionEvent e){
			
			 int r1=  JOptionPane.showConfirmDialog(null,"Close Program ?"," Confirm ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
			     if(r1==JOptionPane.YES_OPTION){
					 dispose();
				 }
		 }
		 });
		 
		 
		 
		 bg.add(pan2);
		 this.add(mpanel);
		
	}
	
	
	
	
	
	public static void main(String []args){
		MainPanel frame=new MainPanel();
		frame.setVisible(true);
		
    }
	
	
}