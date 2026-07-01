import DatebaseConnectionJDBC.DbConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.border.Border;

public class UserLogin implements ActionListener {

    JFrame frame=new JFrame();
    JLabel textDetails=new JLabel();
    JLabel backImage;
    JLabel iconLabel;

    JLabel mobileNumberText=new JLabel();
    JTextField mobileNumberField=new JTextField();
    JLabel passwordText=new JLabel();
    JPasswordField passwordField=new JPasswordField();

    JButton loginButton=new JButton();
    JButton resetButton=new JButton();
    JLabel messLable=new JLabel();

    Border border=BorderFactory.createLineBorder(Color.BLACK,2);
    Font textFont1 = new Font("Mv", Font.BOLD, 18);
    Font textFont2 = new Font("Mv", Font.PLAIN, 15);
    Color whiteColor=Color.WHITE;

    String userName;
    String surName;
    String dateOfBirth;
    String gender;
    String mobileNumber;
    String  password;

    UserLogin(){
        frame.setTitle("Login Info");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 700);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        textDetails.setText("Welcome To Sign Up Page");
        textDetails.setForeground(whiteColor);
        textDetails.setFont(new Font("Mv", Font.BOLD, 28));
        textDetails.setBounds(170,200,380,35);

        ImageIcon a1 = new ImageIcon(ClassLoader.getSystemResource("Images/loginBackImage.jpg"));
        Image a2 = a1.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon a3 = new ImageIcon(a2);
        backImage = new JLabel(a3);
        backImage.setBounds(0, 0, 700, 700);

        ImageIcon b1=new ImageIcon(ClassLoader.getSystemResource("Images/Admin.png"));
        Image b2=b1.getImage().getScaledInstance(140,140,Image.SCALE_DEFAULT);
        ImageIcon b3=new ImageIcon(b2);
        iconLabel=new JLabel(b3);
        iconLabel.setBounds(260,50,140,140);

        mobileNumberText.setText("Mobile Number:");
        mobileNumberText.setBounds(180, 270, 190, 25);
        mobileNumberText.setForeground(whiteColor);
        mobileNumberText.setFont(textFont1);

        mobileNumberField.setBounds(340, 268, 190, 36);
        mobileNumberField.setBorder(border);
        mobileNumberField.setFont(textFont2);

        passwordText.setText("Password:");
        passwordText.setBounds(180, 350, 190, 25);
        passwordText.setForeground(whiteColor);
        passwordText.setFont(textFont1);

        passwordField.setBounds(340, 350, 190, 36);
        passwordField.setBorder(border);
        passwordField.setFont(textFont2);

        loginButton.setText("Login");
        loginButton.setBounds(220, 450, 120, 36);
        loginButton.setFont(new Font("Bold", Font.BOLD, 17));
        loginButton.addActionListener(this);
        loginButton.setFocusable(false);
        loginButton.setForeground(whiteColor);
        loginButton.setBackground(new Color(0x141d27));
        loginButton.setOpaque(true);

        resetButton.setText("Reset");
        resetButton.setBounds(350, 450, 130, 36);
        resetButton.setFont(new Font("Bold", Font.BOLD, 15));
        resetButton.addActionListener(this);
        resetButton.setFocusable(false);
        resetButton.setForeground(whiteColor);
        resetButton.setBackground(new Color(0x141d27));
        resetButton.setOpaque(true);

        messLable.setBounds(230, 560, 300, 35);
        messLable.setFont(new Font("MV", Font.ITALIC, 25));

        frame.add(iconLabel);
        frame.add(textDetails);
        frame.add(mobileNumberText);
        frame.add(mobileNumberField);
        frame.add(passwordText);
        frame.add(passwordField);
        frame.add(loginButton);
        frame.add(resetButton);
        frame.add(messLable);
        frame.add(backImage);
        frame.setVisible(true);
    }

    String getMobileNumber;
    String getPassword;

    @Override
    public void actionPerformed(ActionEvent e) {
     if(e.getSource()==loginButton) {
         getMobileNumber = mobileNumberField.getText();
         getPassword = String.valueOf(passwordField.getText());
         fun();  }

  else if(e.getSource()==resetButton){
      mobileNumberField.setText("");
      passwordField.setText(""); } }

    public void fun(){
    Connection connection= DbConnection.getConnection();

    try{
        String query = "SELECT *FROM contain WHERE mobile_number= ? AND pass_word= ?";
        PreparedStatement prep = connection.prepareStatement(query);
        prep.setString(1, getMobileNumber);
        prep.setString(2, getPassword);

        ResultSet resultSet = prep.executeQuery();
        while (resultSet.next()) {
            userName = resultSet.getString("first_name");
            surName = resultSet.getString("last_name");
            dateOfBirth = resultSet.getString("date_of_birth");
            gender = resultSet.getString("gender");
            mobileNumber = resultSet.getString("mobile_number");
            password = resultSet.getString("pass_word");}

        if(getMobileNumber.equals(mobileNumber) && getPassword.equals(password)) {
            frame.dispose();
            Notepad notepad=new Notepad(userName,surName,dateOfBirth,gender,mobileNumber,password); }
        else{
            messLable.setForeground(Color.RED);
            messLable.setText("Wrong Num and Pass"); }

        } catch(SQLException e){
        e.printStackTrace(); }
}}