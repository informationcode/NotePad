import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MobileNum extends JFrame implements ActionListener {
    JLabel iconLabel;
    JLabel textLabel1;
    JLabel textLabel2;

    JTextField numberField;
    JLabel numberText;

    JButton nextButton;
    JLabel messLabel=new JLabel();

    String userName;
    String surName;
    String dateOfBirth;
    String gender;

    MobileNum(String userName,String surName,String dateOfBirth,String gender){
        this();
        this.userName=userName;
        this.surName=surName;
        this.dateOfBirth=dateOfBirth;
        this.gender=gender; }

    MobileNum(){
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

        textLabel1 =new JLabel();
        textLabel1.setText("What's your moblie number? ");
        textLabel1.setFont(new Font("MV",Font.BOLD,25));
        textLabel1.setBounds(180,190,400,32);

        textLabel2=new JLabel();
        textLabel2.setText("<html>"+
                "Enter the moblie number on which you can be <br>" +
                "contacted. No one will see this on your profile." +
                "</html>");
        textLabel2.setFont(new Font("MV",Font.PLAIN,19));
        textLabel2.setForeground(new Color(0X5E5E5E));
        textLabel2.setBounds(180,230,400,100);

        numberText=new JLabel();
        numberText.setText("Mobile number");
        numberText.setBounds(180,335,160,40);
        numberText.setFont(new Font("MV",Font.ROMAN_BASELINE,20));
        numberText.setForeground(new Color(0x878787));

        numberField=new JTextField();
        numberField.setBounds(180,373,280,40);
        numberField.setFont(new Font("MV",Font.ROMAN_BASELINE,19));

        nextButton=new JButton();
        nextButton.setText("Next");
        nextButton.setBounds(180,440,280,40);
        nextButton.setFocusable(false);
        nextButton.setBackground(new Color(0x00BFFF));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFont(new Font("MV",Font.PLAIN,20));
        nextButton.addActionListener(this);

        messLabel.setBounds(160,520,450,36);
        messLabel.setFont(new Font("MV",Font.ITALIC,25));

        this.add(iconLabel);
        this.add(textLabel1);
        this.add(textLabel2);
        this.add(numberText);
        this.add(numberField);
        this.add(nextButton);
        this.add(messLabel);
        this.setVisible(true);
    }

    String mobileNumber;

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextButton) {
            mobileNumber=numberField.getText();
            int mobileNumberLen=mobileNumber.length();

        if(!mobileNumber.equals("")) {
        if(mobileNumberLen == 10){
            this.dispose();
            Otp otp = new Otp(userName, surName, dateOfBirth, gender, mobileNumber); }
        else{
            messLabel.setText("Enter valid Mobile Number");
            messLabel.setForeground(Color.RED);
            numberField.setBorder(BorderFactory.createLineBorder(Color.RED)); }}

        else {
            messLabel.setText("Please Enter Mobile Number");
            messLabel.setForeground(Color.RED);
            numberField.setBorder(BorderFactory.createLineBorder(Color.RED)); } } }
}