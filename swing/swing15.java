import javax.swing.*; 
 
class swing15 { 
    public static void main(String[] args) { 
        JFrame frame = new JFrame("JTable Demo"); 
 
        String data[][] = { 
            {"101", "Amit", "BCA"}, 
            {"102", "Neha", "MCA"}, 
            {"103", "Ravi", "BTech"} 
        }; 
 
        String column[] = {"ID", "Name", "Course"}; 
 
        JTable table = new JTable(data, column); 
        JScrollPane sp = new JScrollPane(table); 
 
        frame.add(sp); 
        frame.setSize(400, 200); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    } 
} 