import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import DatebaseConnectionJDBC.DbConnection;

public class Password extends JFrame implements ActionListener {

    JLabel iconLabel;
    JLabel textLabel1;
    JLabel textLabel2;

    JPasswordField passwordField;
    JLabel passwordText;

    JButton nextButton;
    JLabel messLabel = new JLabel();

    String userName;
    String surName;
    String dateOfBirth;
    String gender;
    String  mobileNumber;
    String otp;

    Password(String userName,String surName,String dateOfBirth,String gender,String mobileNumber,String otp){
        this();
        this.userName=userName;
        this.surName=surName;
        this.dateOfBirth=dateOfBirth;
        this.gender=gender;
        this.mobileNumber=mobileNumber;
        this.otp=otp;
    }

    Password(){
        this.setTitle("Login Info");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(700, 700);
        this.setLocationRelativeTo(null);
        this.setLayout(null);

        ImageIcon a1=new ImageIcon(ClassLoader.getSystemResource("Images/Admin.png"));
        Image a2=a1.getImage().getScaledInstance(140,140,Image.SCALE_DEFAULT);
        ImageIcon a3=new ImageIcon(a2);
        iconLabel=new JLabel(a3);
        iconLabel.setBounds(250,50,140,140);

        textLabel1 = new JLabel();
        textLabel1.setText("Create a Password");
        textLabel1.setFont(new Font("MV", Font.BOLD, 25));
        textLabel1.setBounds(180, 190, 400, 32);

        textLabel2 = new JLabel();
        textLabel2.setText("<html>" +
                "Create a password with at least six letter or <br>" +
                "numbers. It should be something that others <br> " +
                "can't guees <br>"+
                "</html>");
        textLabel2.setFont(new Font("MV", Font.PLAIN, 19));
        textLabel2.setForeground(new Color(0X5E5E5E));
        textLabel2.setBounds(180, 230, 400, 100);

        passwordText= new JLabel();
        passwordText.setText("Password");
        passwordText.setBounds(180, 350, 160, 40);
        passwordText.setFont(new Font("MV", Font.ROMAN_BASELINE, 20));
        passwordText.setForeground(new Color(0x878787));

        passwordField=new JPasswordField();
        passwordField.setBounds(180,388,280,40);
        passwordField.setFont(new Font("MV",Font.ROMAN_BASELINE,19));

        nextButton = new JButton();
        nextButton.setText("Next");
        nextButton.setBounds(180, 440, 280, 40);
        nextButton.setFocusable(false);
        nextButton.setBackground(new Color(0x00BFFF));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFont(new Font("MV", Font.PLAIN, 20));
        nextButton.addActionListener(this);

        messLabel.setBounds(180,520,450,36);
        messLabel.setFont(new Font("MV",Font.ITALIC,25));

        this.add(iconLabel);
        this.add(textLabel1);
        this.add(textLabel2);
        this.add(passwordText);
        this.add(passwordField);
        this.add(nextButton);
        this.add(messLabel);
        this.setVisible(true);
    }

    String password;

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==nextButton){
        password=passwordField.getText();
        int passwordLen=password.length();

        if(!password.equals("")){
        if(passwordLen>=6) {
            fun();
            this.dispose();
        Notepad notePadApp=new Notepad(userName,surName,dateOfBirth,gender,mobileNumber,password); }

        else{
            messLabel.setText("Enter Six digit Password");
            messLabel.setForeground(Color.RED); } }

        else{
            messLabel.setText("Please Enter Password");
            messLabel.setForeground(Color.RED); } } }

    public void fun(){
        Connection connection = DbConnection.getConnection();
        try {
            String insert_sql_query = "INSERT INTO contain(first_name,last_name,date_of_birth,gender,mobile_number,otp_code,pass_word ) VALUES(?,?,?,?,?,?,?)";

            PreparedStatement prep = connection.prepareStatement(insert_sql_query);
            prep.setString(1, userName);
            prep.setString(2, surName);
            prep.setString(3, dateOfBirth);
            prep.setString(4, gender);
            prep.setString(5, mobileNumber);
            prep.setString(6, otp);
            prep.setString(7, password);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Data Insert ", "Message", JOptionPane.INFORMATION_MESSAGE); }
            else {
                JOptionPane.showMessageDialog(null, "Data Can't Insert", "Waring", JOptionPane.WARNING_MESSAGE); } }

        catch (SQLException e) {
            e.printStackTrace(); } }
}