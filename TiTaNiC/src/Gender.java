import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Gender extends JFrame implements ActionListener {

    JLabel iconLabel;
    JLabel textLabel1;
    JLabel textLabel2;

    JRadioButton maleRadio1;
    JRadioButton femaleRadio1;
    JRadioButton otherRadio1;
    ButtonGroup groupRadio;

    JButton nextButton;
    JLabel messLabel=new JLabel();

    String userName;
    String surName;
    String dateOfBirth;

    Gender(String userName,String surName,String dateOfBirth){
        this();
        this.userName=userName;
        this.surName=surName;
        this.dateOfBirth=dateOfBirth; }

    Gender(){
        this.setTitle("Login Info");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(700,700);
        this.setLocationRelativeTo(null);
        this.setLayout(null);

        ImageIcon a1=new ImageIcon(ClassLoader.getSystemResource("Images/Admin.png"));
        Image a2=a1.getImage().getScaledInstance(140,140,Image.SCALE_DEFAULT);
        ImageIcon a3=new ImageIcon(a2);
        iconLabel=new JLabel(a3);
        iconLabel.setBounds(250,50,140,140);

        textLabel1 =new JLabel();
        textLabel1.setText("What's your gender? ");
        textLabel1.setFont(new Font("MV",Font.BOLD,25));
        textLabel1.setBounds(180,190,300,32);

        textLabel2=new JLabel();
        textLabel2.setText("<html>" +
                "You ca change who sees your gender on <br>" +
                "your profile later." +
                "</html");
        textLabel2.setFont(new Font("MV",Font.PLAIN,20));
        textLabel2.setForeground(new Color(0X5E5E5E));
        textLabel2.setBounds(180,230,400,80);

        maleRadio1=new JRadioButton("Male");
        maleRadio1.setBounds(180,340,300,40);
        maleRadio1.setIconTextGap(-290);
        maleRadio1.setBackground(Color.WHITE);
        maleRadio1.setFont(new Font("MV",Font.PLAIN,20));
        maleRadio1.setFocusable(false);
        maleRadio1.addActionListener(this);

        femaleRadio1=new JRadioButton("Female");
        femaleRadio1.setBounds(180,390,300,40);
        femaleRadio1.setIconTextGap(-290);
        femaleRadio1.setBackground(Color.WHITE);
        femaleRadio1.setFont(new Font("MV",Font.PLAIN,20));
        femaleRadio1.setFocusable(false);
        femaleRadio1.addActionListener(this);

        otherRadio1=new JRadioButton("Other");
        otherRadio1.setBounds(180,440,300,40);
        otherRadio1.setIconTextGap(-290);
        otherRadio1.setBackground(Color.WHITE);
        otherRadio1.setFont(new Font("MV",Font.PLAIN,20));
        otherRadio1.setFocusable(false);
        otherRadio1.addActionListener(this);

        groupRadio=new ButtonGroup();
        groupRadio.add(maleRadio1);
        groupRadio.add(femaleRadio1);
        groupRadio.add(otherRadio1);

        nextButton=new JButton();
        nextButton.setText("Next");
        nextButton.setBounds(183,530,295,36);
        nextButton.setFocusable(false);
        nextButton.setBackground(new Color(0x00BFFF));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFont(new Font("MV",Font.PLAIN,20));
        nextButton.addActionListener(this);

        messLabel.setBounds(200,600,300,36);
        messLabel.setFont(new Font("MV",Font.ITALIC,25));

        this.add(iconLabel);
        this.add(textLabel1);
        this.add(textLabel2);
        this.add(femaleRadio1);
        this.add(maleRadio1);
        this.add(otherRadio1);
        this.add(nextButton);
        this.add(messLabel);
        this.setVisible(true);
    }

    boolean maleGender;
    boolean femaleGender;
    boolean otherGender;
    String gender;

    @Override
    public void actionPerformed(ActionEvent e) {
        if(maleRadio1.isSelected()){
            gender=maleRadio1.getText();
            maleGender=true; }

        else if(femaleRadio1.isSelected()){
            gender=femaleRadio1.getText();
            femaleGender=true; }

        else if(otherRadio1.isSelected()){
            gender=femaleRadio1.getText();
            otherGender=true; }

        if(e.getSource()==nextButton){
            if(maleGender==true || femaleGender==true || otherGender==true){
                this.dispose();
                MobileNum mobileNum=new MobileNum(userName,surName,dateOfBirth,gender); }

            else{
                messLabel.setText("Please Select Gender");
                messLabel.setForeground(Color.RED); } } }
}