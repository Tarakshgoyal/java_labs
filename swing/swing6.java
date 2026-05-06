import javax.swing.*; 
 
class swing6 { 
    public static void main(String[] args) { 
        JFrame frame = new JFrame("CheckBox Demo"); 
        JCheckBox c1 = new JCheckBox("Java"); 
        JCheckBox c2 = new JCheckBox("Python"); 
        JCheckBox c3 = new JCheckBox("C++"); 
 
        frame.setLayout(null); 
 
        c1.setBounds(100, 50, 100, 30); 
        c2.setBounds(100, 80, 100, 30); 
        c3.setBounds(100, 110, 100, 30); 
 
        frame.add(c1); 
        frame.add(c2); 
        frame.add(c3); 
 
        frame.setSize(300, 250); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    } 
} 