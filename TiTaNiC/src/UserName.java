import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UserName extends JFrame implements ActionListener {

    JLabel iconLabel;
    JLabel textLabel1;
    JLabel textLabel2;

    JLabel userNameText;
    JTextField userNameField;
    JLabel surNameText;
    JTextField surNameField;

    JButton nextButton;
    JLabel messLabel = new JLabel();

    UserName() {
        this.setTitle("Login Info");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(700, 700);
        this.setLocationRelativeTo(null);
        this.setLayout(null);

        ImageIcon a1 = new ImageIcon(ClassLoader.getSystemResource("Images/Admin.png"));
        Image a2 = a1.getImage().getScaledInstance(140, 140, Image.SCALE_DEFAULT);
        ImageIcon a3 = new ImageIcon(a2);
        iconLabel = new JLabel(a3);
        iconLabel.setBounds(260, 50, 140, 140);

        textLabel1 = new JLabel();
        textLabel1.setText("What's your name? ");
        textLabel1.setFont(new Font("MV", Font.BOLD, 25));
        textLabel1.setBounds(190, 210, 260, 32);

        textLabel2 = new JLabel();
        textLabel2.setText("Enter the name you use in real life. ");
        textLabel2.setFont(new Font("MV", Font.PLAIN, 21));
        textLabel2.setForeground(new Color(0X5E5E5E));
        textLabel2.setBounds(190, 248, 340, 30);

        userNameText = new JLabel();
        userNameText.setText("First name");
        userNameText.setBounds(170, 325, 110, 35);
        userNameText.setFont(new Font("MV", Font.ROMAN_BASELINE, 20));
        userNameText.setForeground(new Color(0x878787));

        userNameField = new JTextField();
        userNameField.setBounds(170, 360, 150, 42);
        userNameField.setFont(new Font("MV", Font.ROMAN_BASELINE, 19));
        userNameField.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        surNameText = new JLabel();
        surNameText.setText("Surname");
        surNameText.setBounds(370, 325, 110, 35);
        surNameText.setFont(new Font("MV", Font.ROMAN_BASELINE, 20));
        surNameText.setForeground(new Color(0x878787));

        surNameField = new JTextField();
        surNameField.setBounds(370, 360, 150, 42);
        surNameField.setFont(new Font("MV", Font.ROMAN_BASELINE, 19));
        surNameField.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        nextButton = new JButton();
        nextButton.setText("Next");
        nextButton.setBounds(190, 435, 300, 40);
        nextButton.setFocusable(false);
        nextButton.setBackground(new Color(0x00BFFF));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFont(new Font("MV", Font.PLAIN, 20));
        nextButton.addActionListener(this);

        messLabel.setBounds(220, 520, 300, 36);
        messLabel.setFont(new Font("MV", Font.ITALIC, 25));

        this.add(iconLabel);
        this.add(textLabel1);
        this.add(textLabel2);
        this.add(userNameText);
        this.add(userNameField);
        this.add(surNameText);
        this.add(surNameField);
        this.add(nextButton);
        this.add(messLabel);
        this.setVisible(true);
    }

    String userName;
    String surName;

    @Override
    public void actionPerformed(ActionEvent e) {
    if(e.getSource()==nextButton){
        userName=userNameField.getText();
        surName=surNameField.getText();

        int getCountUserNameLen=userName.length();
        int getCountSurNameLen=surName.length();

    if(!userName.equals("") && !surName.equals("")){
    if(getCountUserNameLen>=3   && getCountSurNameLen>=3){
        this.dispose();
    DateOfBirth dateOfBirth=new DateOfBirth(userName,surName); }

    else {
        messLabel.setText("Enter Valid Name");
        messLabel.setForeground(Color.RED);
        userNameField.setBorder(BorderFactory.createLineBorder(Color.RED)); } }

    else if(userName.equals("")){
        messLabel.setText("Enter Your Name");
        messLabel.setForeground(Color.RED);
        userNameField.setBorder(BorderFactory.createLineBorder(Color.RED)); }

    else {
        messLabel.setText("Enter Your SurName");
        messLabel.setForeground(Color.RED);
        userNameField.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));
        surNameField.setBorder(BorderFactory.createLineBorder(Color.RED)); } } }
}