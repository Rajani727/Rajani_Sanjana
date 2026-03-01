package HospitalMangementSystem;

import javax.swing.*;
import java.awt.*;

public class LoginDashboard extends JFrame {

    JTextField userField;
    JPasswordField passField;
    JButton loginBtn;
    JPanel dashboardPanel;

    public LoginDashboard() {
        setTitle("Hospital Management System");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Load background image
        ImageIcon icon = new ImageIcon("C:\\HospitalMangement\\better.jpg");
        Image img = icon.getImage().getScaledInstance(600, 400, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img));
        background.setLayout(null); // allow adding components on top
        setContentPane(background);

        // Login Section
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 30, 80, 25);
        background.add(userLabel);

        userField = new JTextField();
        userField.setBounds(150, 30, 150, 25);
        background.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 70, 80, 25);
        background.add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150, 70, 150, 25);
        background.add(passField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(320, 50, 100, 30);
        background.add(loginBtn);

        // Dashboard Panel (hidden initially)
        dashboardPanel = new JPanel();
        dashboardPanel.setBounds(50, 120, 500, 200);
        dashboardPanel.setLayout(null);
        dashboardPanel.setBorder(BorderFactory.createTitledBorder("Dashboard"));
        dashboardPanel.setVisible(false);
        background.add(dashboardPanel);

        // Buttons inside dashboard
        JButton patientBtn = new JButton("Patient Module");
        patientBtn.setBounds(50, 50, 180, 40);
        dashboardPanel.add(patientBtn);

        JButton doctorBtn = new JButton("Doctor Module");
        doctorBtn.setBounds(270, 50, 180, 40);
        dashboardPanel.add(doctorBtn);

        // Action Listeners
        loginBtn.addActionListener(e -> loginAction());
        patientBtn.addActionListener(e -> new HospitalMangement()); // open patient module
        doctorBtn.addActionListener(e -> new DoctorModule());      // open doctor module

        setVisible(true);
    }

    private void loginAction() {
        String username = userField.getText().trim();
        String password = new String(passField.getPassword()).trim();

        if (username.equals("admin") && password.equals("admin123")) {
            JOptionPane.showMessageDialog(this, "Login Successful!");
            dashboardPanel.setVisible(true);  // show dashboard after login
            loginBtn.setEnabled(false);       // disable login after success
            userField.setEnabled(false);
            passField.setEnabled(false);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
        }
    }

    public static void main(String[] args) {
        new LoginDashboard();
    }
}