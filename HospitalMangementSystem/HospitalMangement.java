package HospitalMangementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.List;

public class HospitalMangement extends JFrame {

    JTextField nameField, ageField, contactField;
    JComboBox<String> doctorCombo;
    JTable table;
    DefaultTableModel model;

    public HospitalMangement() {
        setTitle("Patient Management System");
        setSize(800, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 50, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(80, 20, 150, 25);
        add(nameField);

        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(250, 20, 50, 25);
        add(ageLabel);

        ageField = new JTextField();
        ageField.setBounds(290, 20, 50, 25);
        add(ageField);

        JLabel contactLabel = new JLabel("Contact:");
        contactLabel.setBounds(360, 20, 60, 25);
        add(contactLabel);

        contactField = new JTextField();
        contactField.setBounds(420, 20, 100, 25);
        add(contactField);

        JLabel doctorLabel = new JLabel("Doctor:");
        doctorLabel.setBounds(540, 20, 60, 25);
        add(doctorLabel);

        doctorCombo = new JComboBox<>();
        doctorCombo.setBounds(600, 20, 150, 25);
        add(doctorCombo);

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(20, 60, 100, 30);
        add(addBtn);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(140, 60, 100, 30);
        add(updateBtn);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(260, 60, 100, 30);
        add(deleteBtn);

        JButton viewBtn = new JButton("View All");
        viewBtn.setBounds(380, 60, 100, 30);
        add(viewBtn);

        // Table
        table = new JTable();
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"ID", "Name", "Age", "Contact", "Room", "Doctor"});
        table.setModel(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 110, 740, 330);
        add(sp);

        loadDoctors();

        // Action Listeners
        addBtn.addActionListener(e -> {
        String name = nameField.getText();
        int age = Integer.parseInt(ageField.getText());
        String contact = contactField.getText();
        String doctor = (String) doctorCombo.getSelectedItem();
        //parameter passed
        PatientOperations.addPatient(name, age, contact , doctor); // No manual ID
        JOptionPane.showMessageDialog(this, "Patient Added!");
        viewAll();
    });


            updateBtn.addActionListener(e -> {
        int row = table.getSelectedRow();
        if (row != -1) {
            int id = (int) table.getValueAt(row, 0); // first column is 'id'
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String contact = contactField.getText();
            String doctor = (String) doctorCombo.getSelectedItem();
            
            PatientOperations.updatePatient(id, name, age, contact,doctor);
            JOptionPane.showMessageDialog(this, "Patient Updated!");
            viewAll();
        } else {
            JOptionPane.showMessageDialog(this, "Select a row to update!");
        }
    });


                deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int id = (int) table.getValueAt(row, 0); // first column is 'id'
                PatientOperations.deletePatient(id);
                JOptionPane.showMessageDialog(this, "Patient Deleted!");
                viewAll();
            } else {
                JOptionPane.showMessageDialog(this, "Select a row to delete!");
            }
        });


        viewBtn.addActionListener(e -> viewAll());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                nameField.setText(table.getValueAt(row, 1).toString());
                ageField.setText(table.getValueAt(row, 2).toString());
                contactField.setText(table.getValueAt(row, 3).toString());
            }
        });

        setVisible(true);
    }
    
    //doctors added to combo box

    private void loadDoctors() {
        doctorCombo.removeAllItems();
        List<String> doctors = PatientOperations.getDoctors();//from doctor module
        for (String d : doctors) {
            doctorCombo.addItem(d);
        }
    }

   
    private void viewAll() {
    try {
        ResultSet rs = PatientOperations.viewPatients();
        model.setRowCount(0);
        
        if (!rs.isBeforeFirst()) { // No rows
        JOptionPane.showMessageDialog(this, "No patients found in the database!");
    } else {
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("id"),        // updated column name
                rs.getString("pname"),
                rs.getInt("page"),
                rs.getString("pcontact"),
                rs.getInt("proom"),
                rs.getString("pdoctor")
            });
        }
    }
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("id"),        // updated column name
                rs.getString("pname"),
                rs.getInt("page"),
                rs.getString("pcontact"),
                rs.getInt("proom"),
                rs.getString("pdoctor")
                 
            });
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    
    public static void main(String[] args) {
        new HospitalMangement();
    }
}























/*package HospitalMangementSystem;

import java.awt.*;
import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;

class LoginPage {

    public LoginPage() {

        JFrame frame = new JFrame("Hospital Management System");
        frame.setSize(1000, 700);
        // setLocationRelativeTo(null);


        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Background image
        ImageIcon icon = new ImageIcon("C:\\HospitalMangement\\img.jpg");


        Image img = icon.getImage().getScaledInstance(1300, 700, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img));
        background.setBounds(0, 0, 1300, 700);
        frame.setContentPane(background);
        background.setLayout(null);

        // Login panel
        JPanel panel = new JPanel();
        panel.setBounds(300, 200, 400, 350);
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // Title
        JLabel title = new JLabel("Hospital Management System");
        title.setBounds(40, 20, 320, 30);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title);

        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(40, 80, 100, 25);
        panel.add(userLabel);

        JTextField userText = new JTextField();
        userText.setBounds(140, 80, 200, 25);
        panel.add(userText);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(40, 130, 100, 25);
        panel.add(passLabel);

        JPasswordField passText = new JPasswordField();
        passText.setBounds(140, 130, 200, 25);
        panel.add(passText);

        // Login button
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(140, 190, 100, 30);
        loginBtn.setBackground(new Color(0, 120, 215));
        loginBtn.setForeground(Color.WHITE);
        panel.add(loginBtn);

        background.add(panel);
        
        loginBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {

        frame.dispose();     // Close login window
        new Dashboard();     // Open new window
    }
});


        frame.setVisible(true);
    }
}

// 🔹 Main Class
public class HospitalMangement {

    public static void main(String[] args) {
        new LoginPage();
    }
}*/
