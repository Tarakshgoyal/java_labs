import javax.swing.*; 
 
class swing9 { 
    public static void main(String[] args) { 
        JFrame frame = new JFrame("PasswordField Demo"); 
 
        JLabel label = new JLabel("Password:"); 
        JPasswordField pf = new JPasswordField(); 
 
        frame.setLayout(null); 
 
        label.setBounds(50, 50, 100, 30); 
        pf.setBounds(130, 50, 120, 30); 
 
        frame.add(label); 
        frame.add(pf); 
 
        frame.setSize(320, 180); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    } 
} 