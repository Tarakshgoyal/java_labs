import javax.swing.*; 
import java.awt.*; 
class swing17 { 
    public static void main(String[] args) { 
        JFrame frame = new JFrame("JPanel Demo"); 
        JPanel panel = new JPanel(); 
 
        panel.setLayout(new FlowLayout()); 
        panel.add(new JButton("OK")); 
        panel.add(new JButton("Cancel")); 
 
        frame.add(panel); 
        frame.setSize(300, 200); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    } 
} 