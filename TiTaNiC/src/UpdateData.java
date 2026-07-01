import DatebaseConnectionJDBC.DbConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.border.Border;

public class UpdateData implements ActionListener {

    JFrame frame;
    JLabel textDetails = new JLabel();
    JLabel backImage;

    JLabel userNameText = new JLabel();
    JLabel surNameText = new JLabel();
    JLabel genderText = new JLabel();
    JLabel mobileNumberText = new JLabel();
    JLabel passwordText = new JLabel();

    JTextField userNameField = new JTextField();
    JTextField surNameField = new JTextField();
    JTextField mobileNumberField = new JTextField();
    JTextField genderField = new JTextField();
    JTextField passwordField = new JTextField();

    JButton updateButton = new JButton();

    Border border = BorderFactory.createLineBorder(Color.BLACK, 2);
    Font textFont2 = new Font("Mv", Font.PLAIN, 18);
    Font textFont1 = new Font("Mv", Font.BOLD, 18);
    Color whiteColor = Color.white;

    String userName;
    String surName;
    String gender;
    String mobileNumber;
    String password;
    String dateOfBirth;

    UpdateData(String userName, String surName, String dateOfBirth, String gender, String mobileNumber, String password) {
        this.userName = userName;
        this.surName = surName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.mobileNumber = mobileNumber;
        this.password = password;

        frame = new JFrame();
        frame.setTitle("Login Info");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 700);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        textDetails.setText("Welcome To Update Page");
        textDetails.setForeground(whiteColor);
        textDetails.setFont(new Font("Mv", Font.BOLD, 28));
        textDetails.setBounds(250, 20, 850, 40);

        ImageIcon a1 = new ImageIcon(ClassLoader.getSystemResource("Images/loginBackImage.jpg"));
        Image a2 = a1.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon a3 = new ImageIcon(a2);
        backImage = new JLabel(a3);
        backImage.setBounds(0, 0, 700, 700);

        userNameText.setText("Update First name:");
        userNameText.setFont(textFont1);
        userNameText.setForeground(whiteColor);
        userNameText.setBounds(220, 85, 320, 24);
        userNameField.setText(userName);
        userNameField.setBounds(220, 110, 320, 35);
        userNameField.setBorder(border);
        userNameField.setFont(textFont2);

        surNameText.setText("Update Last name:");
        surNameText.setFont(textFont1);
        surNameText.setForeground(whiteColor);
        surNameText.setBounds(220, 160, 320, 24);
        surNameField.setText(surName);
        surNameField.setBounds(220, 185, 320, 35);
        surNameField.setBorder(border);
        surNameField.setFont(textFont2);

        genderText.setText("Update your Gender:");
        genderText.setFont(textFont1);
        genderText.setForeground(whiteColor);
        genderText.setBounds(220, 235, 290, 24);
        genderField.setText(gender);
        genderField.setBounds(220, 260, 320, 35);
        genderField.setBorder(border);
        genderField.setFont(textFont2);

        mobileNumberText.setText("Moblie Number:");
        mobileNumberText.setFont(textFont1);
        mobileNumberText.setForeground(whiteColor);
        mobileNumberText.setBounds(220, 310, 290, 24);
        mobileNumberField.setText(mobileNumber);
        mobileNumberField.setBounds(220, 335, 320, 35);
        mobileNumberField.setBorder(border);
        mobileNumberField.setFont(textFont2);
        mobileNumberField.setEditable(false);

        passwordText.setText("Password");
        passwordText.setFont(textFont1);
        passwordText.setForeground(whiteColor);
        passwordText.setBounds(220, 385, 320, 24);
        passwordField.setText(password);
        passwordField.setBounds(220, 410, 320, 35);
        passwordField.setBorder(border);
        passwordField.setFont(textFont2);

        updateButton.setText("Update");
        updateButton.setBounds(220, 550, 320, 38);
        updateButton.setFont(new Font("Bold", Font.BOLD, 17));
        updateButton.setFocusable(false);
        updateButton.setForeground(whiteColor);
        updateButton.setBackground(new Color(0x141d27));
        updateButton.setOpaque(true);
        updateButton.addActionListener(this);

        frame.add(textDetails);
        frame.add(userNameText);
        frame.add(userNameField);
        frame.add(surNameText);
        frame.add(surNameField);
        frame.add(mobileNumberText);
        frame.add(mobileNumberField);
        frame.add(genderText);
        frame.add(genderField);
        frame.add(passwordText);
        frame.add(passwordField);
        frame.add(updateButton);
        frame.add(backImage);
        frame.setVisible(true);
    }

    String getUserName;
    String getSurName;
    String getGender;
    String getMobileNumber;
    String getPassword;

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == updateButton) {
            getUserName = userNameField.getText();
            getSurName= surNameField.getText();
            getGender=genderField.getText();
            getMobileNumber = mobileNumberField.getText();
            getPassword = passwordField.getText();

            if(!getUserName.equals("") || !getSurName.equals("") || !getGender.equals("")  ||!getMobileNumber.equals("") || !getPassword.equals("")) {
                fun();
                frame.setVisible(false);
            MyFrofile frofile=new MyFrofile(getUserName,getSurName,dateOfBirth,getGender,getMobileNumber,getPassword); }

            else {
                JOptionPane.showMessageDialog(null, "Data Can't Insert", "Login Page Information", JOptionPane.WARNING_MESSAGE); }}
        else {
            JOptionPane.showMessageDialog(null, "Data Can't Insert", "Login Page Information", JOptionPane.WARNING_MESSAGE); }
    }

    public void fun(){
        Connection connection = DbConnection.getConnection();

        try {
            String query1 = "UPDATE contain SET first_name =?     WHERE mobile_number =?";
            String query2 = "UPDATE contain SET last_name =?      WHERE mobile_number =?";
            String query3 = "UPDATE contain SET gender =?          WHERE mobile_number = ?";
            String query4 = "UPDATE contain SET mobile_number =?  WHERE mobile_number =?";
            String query5 = "UPDATE contain SET pass_word =?      WHERE mobile_number =?";

            PreparedStatement prp1 = connection.prepareStatement(query1);
            prp1.setString(1, getUserName);//first name
            prp1.setString(2, getMobileNumber); //email

            PreparedStatement prp2 = connection.prepareStatement(query2);
            prp2.setString(1, getSurName);//last name
            prp2.setString(2, getMobileNumber); //email

            PreparedStatement prp3 = connection.prepareStatement(query3);
            prp3.setString(1, getGender);//last name
            prp3.setString(2, getMobileNumber); //email

            PreparedStatement prp4 = connection.prepareStatement(query4);
            prp4.setString(1, getMobileNumber);//date of birth
            prp4.setString(2, getMobileNumber); //email

            PreparedStatement prp5 = connection.prepareStatement(query5);
            prp5.setString(1,getPassword);//moblie num
            prp5.setString(2, getMobileNumber); //email

            int rowAffected1 = prp1.executeUpdate();
            int rowAffected2 = prp2.executeUpdate();
            int rowAffected3 = prp3.executeUpdate();
            int rowAffected4 = prp4.executeUpdate();
            int rowAffected5 = prp5.executeUpdate();

            System.out.println("username "+getUserName);
            System.out.println("surname "+getSurName);
            System.out.println("Gender "+getGender);
            System.out.println("mobileNumber "+getMobileNumber);
            System.out.println("Password "+getPassword);

            if (rowAffected1 > 0 || rowAffected2 > 0 || rowAffected3 > 0 || rowAffected4 > 0 || rowAffected5 > 0) {
                JOptionPane.showMessageDialog(null, "Data successFul Update", "Update Data", JOptionPane.INFORMATION_MESSAGE); }
            else {
                JOptionPane.showMessageDialog(null, "Data Can not Update", "Update Data", JOptionPane.WARNING_MESSAGE); } }
        catch (SQLException e) {
            e.printStackTrace(); } }
}