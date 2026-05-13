package cce;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class AccountManagementSystem extends JFrame {

    private static final String FILE_NAME = "users.txt";
    private static final String DELIMITER = "#";

    // Login
    private JTextField txtLoginUser;
    private JPasswordField txtLoginPass;

    // Register
    private JTextField txtRegUser, txtRegName;
    private JPasswordField txtRegPass;

    // Management
    private JTextField txtUser, txtPass, txtName;
    private DefaultTableModel model;
    private JTable table;
    private ArrayList<String> lines;

    // bg private
    private JLabel bg;

    public AccountManagementSystem() {

        setTitle("Account Management System");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        
        ImageIcon logo = new ImageIcon(getClass().getResource("/cce/catlogo.jpg"));
        setIconImage(logo.getImage());
        
    //bg2 global
        bg = new JLabel();
        bg.setBounds(0, 0, 900, 600);
        bg.setLayout(null);

        ImageIcon icon = new ImageIcon(getClass().getResource("/cce/bg.jpg"));

        Image scaled = icon.getImage().getScaledInstance(
                900, 600, Image.SCALE_SMOOTH);

        bg.setIcon(new ImageIcon(scaled));

        setContentPane(bg);

        loginPage();

        setVisible(true);
    }

    //login only
    
    void loginPage() {

        JLabel login = new JLabel("LOGIN");
        login.setFont(new Font("Verdana", Font.BOLD, 70));
        login.setBounds(325, 70, 300, 60);
        bg.add(login);

        bg.add(new JLabel("Username")).setBounds(300, 150, 100, 20);
        txtLoginUser = new JTextField();
        txtLoginUser.setBounds(300, 175, 250, 30);
        bg.add(txtLoginUser);

        bg.add(new JLabel("Password")).setBounds(300, 220, 100, 20);
        txtLoginPass = new JPasswordField();
        txtLoginPass.setBounds(300, 245, 250, 30);
        bg.add(txtLoginPass);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(300, 320, 80, 30);
        bg.add(btnLogin);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(390, 320, 100, 30);
        bg.add(btnRegister);

        JButton btnExit = new JButton("Exit");
        btnExit.setBounds(500, 320, 80, 30);
        bg.add(btnExit);



        bg.revalidate();
        bg.repaint();
    }
    
    // register page (succesful) w register account on top
    // attempt to login if invalid or not
    // management page using jtable
//


    // registered user inside file
    void registerUser() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(txtRegUser.getText() + DELIMITER +
                    String.valueOf(txtRegPass.getPassword()) + DELIMITER +
                    txtRegName.getText());
            bw.newLine();

            JOptionPane.showMessageDialog(this, "Registered!");
        } catch (IOException e) {}
    }



    	//Filehandling
    
    void refreshTable() {
        model.setRowCount(0);

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null)
                model.addRow(line.split(DELIMITER));
        } catch (IOException e) {}
    }

    public static void main(String[] args) {
        new AccountManagementSystem();
    }
}