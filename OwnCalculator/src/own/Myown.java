
package own;
import javax.swing.*;
import java.awt.*;
public class Myown extends JFrame{
    JTextField digit;
    JButton num1,num2,num3,num4,num5,num6,num7,num8,num9,num0;
    Myown()
    {
        JLabel l = new JLabel("Calculator");
        l.setBounds(200, 0, 100, 30);
        l.setFont(new Font("Raleway",Font.BOLD,20));
        add(l);
        
        digit = new JTextField();
        digit.setBounds(0, 0,500,100);
        digit.setFont(new Font("Arial",Font.PLAIN,50));
        add(digit);
        
        num9 = new JButton("9");
        num9.setBounds(0,100,100,100);
        num9.setFont(new Font("Arial",Font.PLAIN,50));
        add(num9);
        
        num8 = new JButton("8");
        num8.setBounds(100,100,100,100);
        num8.setFont(new Font("Arial",Font.PLAIN,50));
        add(num8);
        
        num7 = new JButton("7");
        num7.setBounds(200,100,100,100);
        num7.setFont(new Font("Arial",Font.PLAIN,50));
        add(num7);
        
        num6 = new JButton("6");
        num6.setBounds(0,200,100,100);
        num6.setFont(new Font("Arial",Font.PLAIN,50));
        add(num6);
        
        num5 = new JButton("5");
        num5.setBounds(100,200,100,100);
        num5.setFont(new Font("Arial",Font.PLAIN,50));
        add(num5);
        
        num4 = new JButton("4");
        num4.setBounds(200,200,100,100);
        num4.setFont(new Font("Arial",Font.PLAIN,50));
        add(num4);
        
        num3 = new JButton("3");
        num3.setBounds(0,300,100,100);
        num3.setFont(new Font("Arial",Font.PLAIN,50));
        add(num3);
        
        num2 = new JButton("2");
        num2.setBounds(100,300,100,100);
        num2.setFont(new Font("Arial",Font.PLAIN,50));
        add(num2);
        
        num1 = new JButton("9");
        num1.setBounds(200,300,100,100);
        num1.setFont(new Font("Arial",Font.PLAIN,50));
        add(num1);
        
        setLayout(null);
        setSize(500,500);
        setLocation(0,0);
        setVisible(true);
    }
    public static void main(String args[])
    {
        new Myown();
    }
}
