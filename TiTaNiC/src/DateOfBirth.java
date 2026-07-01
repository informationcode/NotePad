import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.toedter.calendar.JDateChooser;

public class DateOfBirth extends JFrame implements ActionListener {

    JLabel iconLabel;
    JLabel textLabel1;
    JLabel textLabel2;

    JLabel dobYearText = new JLabel();
    JDateChooser dateChooser;

    JButton nextButton;
    JLabel messLabel = new JLabel();

    String userName;
    String surName;

    DateOfBirth(String userName, String surName) {
        this();
        this.userName = userName;
        this.surName = surName;
    }

    DateOfBirth() {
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
        textLabel1.setText("What's your date of birth? ");
        textLabel1.setFont(new Font("MV", Font.BOLD, 25));
        textLabel1.setBounds(170, 190, 400, 32);

        textLabel2 = new JLabel();
        textLabel2.setText("<html>" +
                "Choose your date of birth." +
                "You can always <br> make this private later." +
                "Why do I need to <br> provide my date of birth?" +
                "</html>");

        textLabel2.setFont(new Font("MV", Font.PLAIN, 19));
        textLabel2.setForeground(new Color(0X5E5E5E));
        textLabel2.setBounds(170, 230, 400, 100);

        dobYearText.setText("Date of birth (0 year old)");
        dobYearText.setBounds(170, 350, 320, 22);
        dobYearText.setFont(new Font("Mv", Font.PLAIN, 15));

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105, 105, 105));
        dateChooser.setBounds(170, 380, 320, 38);
        dateChooser.setFont(new Font("Mv", Font.BOLD, 17));
        dateChooser.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        nextButton = new JButton();
        nextButton.setText("Next");
        nextButton.setBounds(180, 450, 300, 36);
        nextButton.setBackground(new Color(0x00BFFF));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFocusable(false);
        nextButton.setFont(new Font("MV", Font.PLAIN, 20));
        nextButton.addActionListener(this);

        messLabel.setBounds(190, 540, 400, 36);
        messLabel.setFont(new Font("MV", Font.ITALIC, 25));

        this.add(iconLabel);
        this.add(textLabel1);
        this.add(textLabel2);
        this.add(dobYearText);
        this.add(dateChooser);
        this.add(nextButton);
        this.add(messLabel);
        this.setVisible(true);
    }
    String dateOfBirth;

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextButton) {
            dateOfBirth = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();

        if(!dateOfBirth.equals("")) {
            this.dispose();
        Gender gender = new Gender(userName, surName, dateOfBirth); }

        else {
            messLabel.setText("Please Enter DateOfBirth");
            messLabel.setForeground(Color.RED);
            dateChooser.setBorder(BorderFactory.createLineBorder(Color.RED)); } } }
}