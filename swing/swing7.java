import javax.swing.*; 
 
class swing7 { 
    public static void main(String[] args) { 
        JFrame frame = new JFrame("RadioButton Demo"); 
 
        JRadioButton r1 = new JRadioButton("Male"); 
        JRadioButton r2 = new JRadioButton("Female"); 
 
        ButtonGroup bg = new ButtonGroup(); 
        bg.add(r1); 
        bg.add(r2); 
 
        frame.setLayout(null); 
 
        r1.setBounds(100, 50, 100, 30); 
        r2.setBounds(100, 90, 100, 30); 
 
        frame.add(r1); 
        frame.add(r2); 
 
        frame.setSize(300, 220); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    } 
} 