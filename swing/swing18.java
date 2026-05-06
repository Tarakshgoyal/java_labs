import javax.swing.*; 
import java.awt.event.*; 
 
class swing18 { 
    public static void main(String[] args) { 
        JFrame frame = new JFrame("Login Form"); 
 
        JLabel userLabel = new JLabel("Username:"); 
        JLabel passLabel = new JLabel("Password:"); 
        JTextField userField = new JTextField(); 
        JPasswordField passField = new JPasswordField(); 
        JButton loginButton = new JButton("Login"); 
        JLabel result = new JLabel(); 
 
        frame.setLayout(null); 
 
        userLabel.setBounds(50, 50, 100, 30); 
        userField.setBounds(150, 50, 150, 30); 
        passLabel.setBounds(50, 100, 100, 30); 
        passField.setBounds(150, 100, 150, 30); 
        loginButton.setBounds(120, 150, 100, 30); 
        result.setBounds(80, 200, 250, 30); 
 
        loginButton.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e) { 
                String user = userField.getText(); 
                String pass = new String(passField.getPassword()); 
 
                if (user.equals("admin") && pass.equals("1234")) { 
                    result.setText("Login Successful"); 
                } else { 
                    result.setText("Invalid Username or Password"); 
                } 
            } 
        }); 
 
        frame.add(userLabel); 
        frame.add(userField); 
        frame.add(passLabel); 
        frame.add(passField); 
        frame.add(loginButton); 
        frame.add(result); 
 
        frame.setSize(400, 300); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    } 
} 