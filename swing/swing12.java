import javax.swing.*; 
import java.awt.*; 
 
class swing12 { 
    public static void main(String[] args) { 
        JFrame frame = new JFrame("FlowLayout Demo"); 
        frame.setLayout(new FlowLayout()); 
 
        frame.add(new JButton("Button 1")); 
        frame.add(new JButton("Button 2")); 
        frame.add(new JButton("Button 3")); 
 
        frame.setSize(300, 200); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    } 
} 
