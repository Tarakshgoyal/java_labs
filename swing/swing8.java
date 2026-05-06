import javax.swing.*; 
 
class swing8 { 
    public static void main(String[] args) { 
        JFrame frame = new JFrame("ComboBox Demo"); 
 
        String courses[] = {"Java", "Python", "C", "C++"}; 
        JComboBox<String> comboBox = new JComboBox<>(courses); 
 
        frame.setLayout(null); 
        comboBox.setBounds(100, 70, 120, 30); 
 
        frame.add(comboBox); 
        frame.setSize(300, 220); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    } 
} 
