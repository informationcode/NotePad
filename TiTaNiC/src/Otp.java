import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Otp extends JFrame implements ActionListener {

    JLabel iconLabel;
    JLabel textLabel1;
    JLabel textLabel2;

    JTextField otpField;
    JLabel otpText;

    JButton nextButton;
    JLabel messLabel = new JLabel();

    String userName;
    String surName;
    String dateOfBirth;
    String gender;
    String mobileNumber;
    static String randomNumberOtp="";

    Otp(String userName,String surName,String dateOfBirth,String gender,String mobileNumber){
        this();
        this.userName=userName;
        this.surName=surName;
        this.dateOfBirth=dateOfBirth;
        this.gender=gender;
        this.mobileNumber=mobileNumber;
    }

    Otp(){
        this.setTitle("Login Info");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(700, 700);
        this.setLocationRelativeTo(null);
        this.setLayout(null);

        ImageIcon a1=new ImageIcon(ClassLoader.getSystemResource("Images/Admin.png"));
        Image a2=a1.getImage().getScaledInstance(140,140,Image.SCALE_DEFAULT);
        ImageIcon a3=new ImageIcon(a2);
        iconLabel=new JLabel(a3);
        iconLabel.setBounds(260,50,140,140);

        Random random=new Random();
        Long rad=Math.abs(random.nextLong(100000));
        randomNumberOtp=""+Math.abs(rad);

        textLabel1 = new JLabel();
        textLabel1.setText("Enter the confirmation code");
        textLabel1.setFont(new Font("MV", Font.BOLD, 25));
        textLabel1.setBounds(170, 190, 400, 32);

        textLabel2 = new JLabel();
        textLabel2.setText("<html>" +
                "To confirm your account, enter the 5-digit <br>" +
                "code that we sent via SMS to <br> " +
                "</html>");
        textLabel2.setFont(new Font("MV", Font.PLAIN, 19));
        textLabel2.setForeground(new Color(0X5E5E5E));
        textLabel2.setBounds(170, 230, 400, 100);

        otpText = new JLabel();
        otpText.setText("Confirmation code :");
        otpText.setBounds(170, 335, 175, 40);
        otpText.setFont(new Font("MV", Font.ROMAN_BASELINE, 20));
        otpText.setForeground(new Color(0x878787));

        JTextField otpShowField=new JTextField(randomNumberOtp);
        otpShowField.setBounds(360, 342, 65, 28);
        otpShowField.setEnabled(false);
        otpShowField.setFont(new Font("MV", Font.ROMAN_BASELINE, 19));

        otpField = new JTextField();
        otpField.setBounds(170, 373, 280, 40);
        otpField.setFont(new Font("MV", Font.ROMAN_BASELINE, 19));

        nextButton = new JButton();
        nextButton.setText("Next");
        nextButton.setBounds(170, 440, 280, 40);
        nextButton.setFocusable(false);
        nextButton.setBackground(new Color(0x00BFFF));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFont(new Font("MV", Font.PLAIN, 20));
        nextButton.addActionListener(this);

        messLabel.setBounds(200, 520, 300, 36);
        messLabel.setFont(new Font("MV", Font.ITALIC, 25));

        this.add(iconLabel);
        this.add(textLabel1);
        this.add(textLabel2);
        this.add(otpText);
        this.add(otpShowField);
        this.add(otpField);
        this.add(nextButton);
        this.add(messLabel);
        this.setVisible(true);

        JOptionPane.showMessageDialog(null,randomNumberOtp,"Number: "+mobileNumber+ "Otp",JOptionPane.INFORMATION_MESSAGE);
    }

    String otp;

    @Override
    public void actionPerformed(ActionEvent e) {
      if(e.getSource()==nextButton){
       otp=otpField.getText();

       if(otp.equals(randomNumberOtp)){
           this.dispose();
           Password pass=new Password(userName,surName,dateOfBirth,gender,mobileNumber,otp); }

       else if (otp.equals("")) {
           messLabel.setText("Please Enter OTP");
           messLabel.setForeground(Color.RED);
           otpField.setBorder(BorderFactory.createLineBorder(Color.RED)); }

       else if (!otp.equals(randomNumberOtp)) {
           messLabel.setText("Enter Valid OTP");
           messLabel.setForeground(Color.RED);
           otpField.setBorder(BorderFactory.createLineBorder(Color.RED)); } } }
}