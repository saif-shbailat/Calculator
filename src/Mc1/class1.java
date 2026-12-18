package Mc1;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class class1 extends JFrame implements ActionListener {

	double result=0;
	String text="" ;
	String num1="";
	String num2="";
	JPanel panel =new JPanel();
	
	JButton button[]=new JButton[16];
	JTextField textuser =new JTextField (20);
	
	
	String num[]= {"1","2","3","-","4","5","6","+","7","8","9","*","c","0","=","/"} ;	
	
	public  class1(){
	
		setTitle("اله حاسبه ");
	setSize(450,500);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setVisible(true);
	
	panel.setLayout(new GridLayout(4,4));
	
	
	for(int i=0 ; i<16 ;i++) {
		
		button[i]=new JButton(num[i]);
		
		
		panel.add(button[i]);
		button[i].addActionListener(this);
		button[i].setFont(new Font("Arial",Font.BOLD,20));
	
		
	}
	button[12].setBackground(Color.RED);
	button[14].setBackground(Color.BLUE);
	
	button[3].setBackground(Color.GREEN);
	button[7].setBackground(Color.GREEN);
	button[11].setBackground(Color.GREEN);
	button[15].setBackground(Color.GREEN);
	add(panel,BorderLayout.CENTER);
	add(textuser,BorderLayout.NORTH);
	
	textuser.setFont(new Font("Arial",Font.PLAIN,20));
	
	
	
	
	}
	
public static void main (String [] args) {
	
	new class1();
}
public void actionPerformed(ActionEvent e) {

	
		
		if(e.getSource()==button[0]) {
			
			text =text +"1";
			
			textuser.setText(text);
		}
		else if (e.getSource()==button[1]) {
		text =text +"2";
		
		textuser.setText(text);
		}
		else if (e.getSource()==button[2]) {
			text =text +"3";
			
			textuser.setText(text);
			}
		else if (e.getSource()==button[3]) {
			text =text +" - ";
			
			textuser.setText(text);
			}
		else if (e.getSource()==button[4]) {
			text =text +"4";
			
			textuser.setText(text);
			}
		else if (e.getSource()==button[5]) {
			text =text +"5";
			
			textuser.setText(text);
			}
		else if (e.getSource()==button[6]) {
			text =text +"6";
			
			textuser.setText(text);
			}
		else if (e.getSource()==button[7]) {
			text =text +" + ";
			
			textuser.setText(text);
			}
		
		else if (e.getSource()==button[8]) {
			text =text +"7";
			
			textuser.setText(text);
			}
		else if (e.getSource()==button[9]) {
			text =text +"8";
			
			textuser.setText(text);
			}
		else if (e.getSource()==button[10]) {
			text =text +"9";
			
			textuser.setText(text);
			}
		else if (e.getSource()==button[11]) {
			text =text +" * ";
			
			textuser.setText(text);
			}
		else if (e.getSource()==button[12]) {
			text ="";
			
			textuser.setText(text);
			}
		else if (e.getSource()==button[13]) {
			text =text +"0";
			
			textuser.setText(text);
			}
		else if (e.getSource()==button[15]) {
			text =text +" / ";
			
			  textuser.setText(text);
		}
		
		else if (e.getSource()==button[14]) {
		
		
			 String value[]= text.split(" ");
			 
			 num1=value[0];
			 num2=value[2];
			 
			  int number1 =Integer.parseInt(num1);
			  int number2 =Integer.parseInt(num2);
			  
			  if(value[1].equals("+")) {
				
				 
				  result =number1+number2;
				
				 System.out.println(Arrays.toString(value));
			  
			  }
			  else if( value[1].equals("-")) {
				
				  
				  result =number1-number2;
				  
				  
			  }
	  else if( value[1].equals("*")) {
		
				  result =number1*number2;
				  
				
			  }
	  else if( value[1].equals(" /")) {
		  
		
			  if(number2!=0) {
				  
				  result =number1/number2; 
			 
			  }
			  
			  }
	  else {
		  text="error";
	  }
			  text=text+" = ";
			  text=text+result;
			  textuser.setText(text);
			  }
		
		

		}
		}
