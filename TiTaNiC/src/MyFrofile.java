import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MyFrofile extends JFrame implements ActionListener {

    JLabel iconLabel;
    JLabel profileText;

    JLabel userNameText;
    JLabel surNameText;
    JLabel dateOfBirthText;
    JLabel genderText;
    JLabel mobileNumberText;
    JLabel passwordText;

    JTextField userNameField;
    JTextField surNameField;
    JTextField dateOfBirthField;
    JTextField genderField;
    JTextField mobileNumberField;
    JTextField passwordField;

    JButton editButton;
    JButton backButton;

    Font font=new Font("MV", Font.PLAIN,22);
    Font font1=new Font("MV",Font.PLAIN,20);

    String userName;
    String surName;
    String dateOfBirth;
    String gender;
    String mobileNumber;
    String password;

    MyFrofile(String userName,String surName,String dateOfBirth,String gender,String mobileNumber,String password){
        this.userName=userName;
        this.surName=surName;
        this.dateOfBirth=dateOfBirth;
        this.gender=gender;
        this.mobileNumber=mobileNumber;
        this.password=password;

        this.setTitle("Login Info");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(700,700);
        this.setLocationRelativeTo(null);
        this.setLayout(null);

        ImageIcon a1=new ImageIcon(ClassLoader.getSystemResource("Images/Admin.png"));
        Image a2=a1.getImage().getScaledInstance(140,140,Image.SCALE_DEFAULT);
        ImageIcon a3=new ImageIcon(a2);
        iconLabel=new JLabel(a3);
        iconLabel.setBounds(250,20,140,140);

        profileText=new JLabel();
        profileText.setText("Profile details");
        profileText.setBounds(250,150,190,25);
        profileText.setFont(new Font("MV",Font.ROMAN_BASELINE,28));

        userNameText=new JLabel();
        userNameText.setText("Name");
        userNameText.setBounds(135,218,150,34);
        userNameText.setFont(font);

        userNameField=new JTextField(userName);
        userNameField.setBounds(390,218,170,36);
        userNameField.setFont(font1);
        userNameField.setEditable(false);
        userNameField.setCaretColor(Color.WHITE);

        surNameText=new JLabel();
        surNameText.setText("Sur Name");
        surNameText.setBounds(135,273,150,34);
        surNameText.setFont(font);

        surNameField=new JTextField(surName);
        surNameField.setBounds(390, 273,170,36);
        surNameField.setFont(font1);
        surNameField.setEditable(false);
        surNameField.setCaretColor(Color.WHITE);

        dateOfBirthText=new JLabel();
        dateOfBirthText.setText("Date Of Birth");
        dateOfBirthText.setBounds(135,328,150,34);
        dateOfBirthText.setFont(font);

        dateOfBirthField=new JTextField(dateOfBirth);
        dateOfBirthField.setBounds(390,328,170,36);
        dateOfBirthField.setFont(font1);
        dateOfBirthField.setEditable(false);
        dateOfBirthField.setCaretColor(Color.WHITE);

        genderText=new JLabel();
        genderText.setText("Gender");
        genderText.setBounds(135,383,150,34);
        genderText.setFont(font);

        genderField=new JTextField(gender);
        genderField.setBounds(390,383,170,36);
        genderField.setFont(font1);
        genderField.setEditable(false);
        genderField.setCaretColor(Color.WHITE);

        mobileNumberText=new JLabel();
        mobileNumberText.setText("phone");
        mobileNumberText.setBounds(135,438,150,34);
        mobileNumberText.setFont(font);

        mobileNumberField=new JTextField(mobileNumber);
        mobileNumberField.setBounds(390,438,170,36);
        mobileNumberField.setFont(font1);
        mobileNumberField.setEditable(false);
        mobileNumberField.setCaretColor(Color.WHITE);

        passwordText=new JLabel();
        passwordText.setText("Password");
        passwordText.setBounds(135,493,150,34);
        passwordText.setFont(font);

        passwordField=new JTextField(password);
        passwordField.setBounds(390,493,170,36);
        passwordField.setFont(font1);
        passwordField.setEditable(false);
        passwordField.setCaretColor(Color.WHITE);

        editButton=new JButton();
        editButton.setText("Edit Profile");
        editButton.setBounds(200,570,280,40);
        editButton.setFocusable(false);
        editButton.setBackground(new Color(0x00BFFF));
        editButton.setForeground(Color.WHITE);
        editButton.setFont(new Font("MV",Font.PLAIN,20));
        editButton.addActionListener(this);

        backButton=new JButton();
        backButton.setText("Back");
        backButton.setBounds(580,500,80,36);
        backButton.setBackground(new Color(0x00BFFF));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusable(false);
        backButton.setFont(new Font("MV",Font.PLAIN,20));
        backButton.addActionListener(this);

        this.add(iconLabel);
        this.add(profileText);
        this.add(userNameText);
        this.add(userNameField);
        this.add(surNameText);
        this.add(surNameField);
        this.add(dateOfBirthText);
        this.add(dateOfBirthField);
        this.add(genderText);
        this.add(genderField);
        this.add(mobileNumberText);
        this.add(mobileNumberField);
        this.add(passwordText);
        this.add(passwordField);
        this.add(editButton);
        this.add(backButton);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==editButton){
            this.dispose();
            UpdateData data= new UpdateData(userName,surName,dateOfBirth,gender,mobileNumber,password); }
    else if(e.getSource()==backButton){
    this.dispose();
    Notepad pad=new Notepad(userName,surName,dateOfBirth,gender,mobileNumber,password);}
    }
}