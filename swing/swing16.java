import javax.swing.*; 
 
class swing16 { 
    public static void main(String[] args) { 
        JFrame frame = new JFrame("Menu Demo"); 
 
        JMenuBar mb = new JMenuBar(); 
        JMenu file = new JMenu("File"); 
        JMenu edit = new JMenu("Edit"); 
 
        JMenuItem i1 = new JMenuItem("New"); 
        JMenuItem i2 = new JMenuItem("Open"); 
        JMenuItem i3 = new JMenuItem("Save"); 
 
        file.add(i1); 
        file.add(i2); 
        file.add(i3); 
 
        mb.add(file); 
        mb.add(edit); 
 
        frame.setJMenuBar(mb); 
        frame.setSize(400, 250); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    } 
} 