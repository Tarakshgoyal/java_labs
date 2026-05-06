import javax.swing.*; 
 
class swing11 { 
    public static void main(String[] args) { 
        String name = JOptionPane.showInputDialog("Enter your name:"); 
        JOptionPane.showMessageDialog(null, "Hello " + name); 
    } 
} 