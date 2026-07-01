import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import javax.swing.event.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class Notepad extends JFrame implements ActionListener,ChangeListener {

    String userName;
    String surName;
    String dateOfBirth;
    String gender;
    String mobileNumber;
    String password;

    Notepad(String userName, String surName, String dateOfBirth, String gender, String mobileNumber, String password) {
        this();
        this.userName = userName;
        this.surName = surName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.mobileNumber = mobileNumber;
        this.password = password;
    }

    JTextArea textArea;
    JScrollPane scrollPane;
    JLabel fontLabel;
    JSpinner fontSize;

    JComboBox fontBox;
    JButton fontColorButton;
    JButton fontBackColorButton;

    JMenuBar menuBar;
    JMenu fileMenu;
    JMenuItem profileItem;
    JMenuItem saveItem;
    JMenuItem openItem;
    JMenuItem exitItem;

    Font font = new Font("Mv", Font.ROMAN_BASELINE, 15);

    Notepad() {
        this.setTitle("Login Info");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(700, 700);
        this.setLocationRelativeTo(null);
        this.setLayout(new FlowLayout());

        textArea = new JTextArea();
        textArea.setLineWrap(true); //auto next line
        // textArea.setWrapStyleWord(true);
        textArea.setFont(new Font("Mv", Font.PLAIN, 20));

        scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(600, 550));
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        fontLabel = new JLabel("Font");
        fontLabel.setFont(new Font("Mv", Font.PLAIN, 22));

        fontSize = new JSpinner();
        fontSize.setPreferredSize(new Dimension(60, 30));
        fontSize.setFont(new Font("Mv", Font.PLAIN, 19));
        fontSize.setValue(20);
        fontSize.addChangeListener(this);

        fontColorButton = new JButton("Color");
        fontColorButton.setPreferredSize(new Dimension(72, 30));
        fontColorButton.setFont(font);
        fontColorButton.setFocusable(false);
        fontColorButton.addActionListener(this);

        fontBackColorButton = new JButton("Color");
        fontBackColorButton.setPreferredSize(new Dimension(72, 30));
        fontBackColorButton.setBackground(Color.LIGHT_GRAY);
        fontBackColorButton.setForeground(Color.WHITE);
        fontBackColorButton.setFont(font);
        fontBackColorButton.setFocusable(false);
        fontBackColorButton.addActionListener(this);

        String[] fonts = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
        fontBox = new JComboBox<>(fonts);
        fontBox.setPreferredSize(new Dimension(160, 30));
        fontBox.setSelectedItem("Arial");
        fontBox.addActionListener(this);

        menuBar = new JMenuBar();
        fileMenu = new JMenu("File");
        fileMenu.setFont(font);

        profileItem = new JMenuItem("Profile");
        profileItem.setFont(font);
        profileItem.addActionListener(this);

        openItem = new JMenuItem("Open");
        openItem.setFont(font);
        openItem.addActionListener(this);

        saveItem = new JMenuItem("Save");
        saveItem.setFont(font);
        saveItem.addActionListener(this);

        exitItem = new JMenuItem("Exit");
        exitItem.setFont(font);
        exitItem.addActionListener(this);

        fileMenu.add(profileItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);

        this.setJMenuBar(menuBar);
        this.add(fontLabel);
        this.add(fontSize);
        this.add(fontBox);
        this.add(fontColorButton);
        this.add(fontBackColorButton);
        //this.add(textArea);
        this.add(scrollPane);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    if(e.getSource() == profileItem) {
        this.dispose();
    MyFrofile myFrofile = new MyFrofile(userName, surName, dateOfBirth, gender, mobileNumber, password); }

    else if(e.getSource() == fontColorButton) {
        JColorChooser chooser = new JColorChooser();
        Color color = chooser.showDialog(null, "C-AC", Color.BLACK);
        textArea.setForeground(color); }

    else if (e.getSource() == fontBackColorButton) {
            JColorChooser chooser = new JColorChooser();
            Color color = chooser.showDialog(null, "C-AC", Color.BLACK);
            textArea.setBackground(color);}

    else if (e.getSource() == fontBox) {
        textArea.setFont(new Font((String)fontBox.getSelectedItem(), Font.PLAIN, textArea.getFont().getSize()));
    }

    else if (e.getSource() == exitItem) {
            System.exit(0); }

    else if(e.getSource()==openItem){
        JFileChooser fileChooser=new JFileChooser();
        fileChooser.setCurrentDirectory(new File("."));

        FileNameExtensionFilter filter=new FileNameExtensionFilter("Text files","txt","HTML file");
        fileChooser.setFileFilter(filter);

        int res=fileChooser.showOpenDialog(null);
        if(res==JFileChooser.APPROVE_OPTION){
        File file=new File(fileChooser.getSelectedFile().getAbsolutePath());
        Scanner fileIn=null;

        try{
            fileIn=new Scanner(file);
        if(file.isFile()){
        while (fileIn.hasNextLine()){
            String line=fileIn.nextLine()+"\n";
            textArea.append(line);} } }

        catch (FileNotFoundException a){
            a.printStackTrace(); }

        finally {
            fileIn.close(); } } }

    else if(e.getSource()==saveItem){
        JFileChooser fileChooser=new JFileChooser();
        fileChooser.setCurrentDirectory(new File("."));

        int res=fileChooser.showSaveDialog(null);
        if(res==JFileChooser.APPROVE_OPTION){
            File file;
            PrintWriter fileOut=null;

        file=new File(fileChooser.getSelectedFile().getAbsolutePath());

        try {
            fileOut=new PrintWriter(file);
            fileOut.println(textArea.getText()); }
        catch (FileNotFoundException a){
            a.printStackTrace(); }

        finally {
            fileOut.close(); } } }
    }

    @Override
    public void stateChanged(ChangeEvent e) {
        if(e.getSource()==fontSize){
        textArea.setFont(new Font(textArea.getFont().getFamily(),Font.PLAIN,(int)fontSize.getValue())); } }
}