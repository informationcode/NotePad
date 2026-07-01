import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MyFrame extends JFrame implements ActionListener {

    JLabel iconLabel;
    JLabel profileText;

    JButton registerButton;
    JButton loginButton;

    MyFrame(){
        this.setTitle("Login Info");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(700,700);
        this.setLocationRelativeTo(null);
        this.setLayout(null);

        ImageIcon a1=new ImageIcon(ClassLoader.getSystemResource("Images/Admin.png"));
        Image a2=a1.getImage().getScaledInstance(140,140,Image.SCALE_DEFAULT);
        ImageIcon a3=new ImageIcon(a2);
        iconLabel=new JLabel(a3);
        iconLabel.setBounds(260,50,140,140);

        profileText=new JLabel();
        profileText.setText("Welcome Page");
        profileText.setBounds(230,200,300,35);
        profileText.setFont(new Font("MV",Font.BOLD,30));

        registerButton=new JButton();
        registerButton.setText("Register Page");
        registerButton.setBounds(190,330,300,40);
        registerButton.setFocusable(false);
        registerButton.setBackground(new Color(0x00BFFF));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("MV",Font.PLAIN,20));
        registerButton.addActionListener(this);

        loginButton=new JButton();
        loginButton.setText("Login Page");
        loginButton.setBounds(190,410,300,40);
        loginButton.setFocusable(false);
        loginButton.setBackground(new Color(0x00BFFF));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("MV",Font.PLAIN,20));
        loginButton.addActionListener(this);

        this.add(iconLabel);
        this.add(profileText);
        this.add(registerButton);
        this.add(loginButton);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==registerButton){
            this.dispose();
            UserName userName=new UserName(); }

        else if(e.getSource()==loginButton){
            this.dispose();
           UserLogin userLogin=new UserLogin();
        } }
}